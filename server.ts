import express from 'express';
import fs from 'node:fs/promises';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const ROOT_DIR = path.resolve(__dirname);
const PORT = Number(process.env.PORT || 3000);
const HOST = '0.0.0.0';

const IGNORED_DIRS = new Set(['node_modules', 'dist', '.git', '.aistudio']);
const BLOCKED_FILES = new Set(['.env', '.env.local']);

interface TreeNode {
  name: string;
  path: string;
  type: 'dir' | 'file';
  children?: TreeNode[];
}

function isSafeRelative(relPath: string): string | null {
  if (!relPath || relPath.includes('\0')) return null;
  const normalized = path.posix.normalize(relPath.replace(/\\/g, '/')).replace(/^\/+/, '');
  if (normalized.startsWith('..') || path.isAbsolute(normalized)) return null;
  const firstSegment = normalized.split('/')[0];
  if (IGNORED_DIRS.has(firstSegment) || BLOCKED_FILES.has(firstSegment)) return null;
  const abs = path.resolve(ROOT_DIR, normalized);
  if (!abs.startsWith(ROOT_DIR + path.sep)) return null;
  return abs;
}

async function buildTree(dir: string, relBase = '', depth = 0): Promise<TreeNode[]> {
  if (depth > 5) return [];
  const entries = await fs.readdir(dir, { withFileTypes: true });
  const result: TreeNode[] = [];
  for (const entry of entries) {
    if (IGNORED_DIRS.has(entry.name) || BLOCKED_FILES.has(entry.name)) continue;
    const rel = relBase ? `${relBase}/${entry.name}` : entry.name;
    if (entry.isDirectory()) {
      const children = await buildTree(path.join(dir, entry.name), rel, depth + 1);
      result.push({ name: entry.name, path: rel, type: 'dir', children });
    } else if (entry.isFile()) {
      result.push({ name: entry.name, path: rel, type: 'file' });
    }
  }
  result.sort((a, b) => (a.type === b.type ? a.name.localeCompare(b.name) : a.type === 'dir' ? -1 : 1));
  return result;
}

const app = express();

app.use('/assets', express.static(path.join(ROOT_DIR, '.github', 'assets')));
app.use(express.static(path.join(ROOT_DIR, 'public')));

app.get('/api/health', (_req, res) => {
  res.json({ ok: true, runtime: 'node', repo: 'b3k7io-dev/Bekode' });
});

app.get('/api/tree', async (_req, res) => {
  try {
    const tree = await buildTree(ROOT_DIR);
    res.json({ tree });
  } catch {
    res.status(500).json({ error: 'Failed to read repository tree' });
  }
});

app.get('/api/file', async (req, res) => {
  const rel = typeof req.query.path === 'string' ? req.query.path : '';
  const abs = isSafeRelative(rel);
  if (!abs) {
    res.status(400).json({ error: 'Invalid file path' });
    return;
  }
  try {
    const stat = await fs.stat(abs);
    if (!stat.isFile()) {
      res.status(400).json({ error: 'Not a file' });
      return;
    }
    if (stat.size > 256 * 1024) {
      res.status(413).json({ error: 'File is larger than 256 KB' });
      return;
    }
    const content = await fs.readFile(abs, 'utf8');
    res.json({ path: rel, size: stat.size, content });
  } catch {
    res.status(404).json({ error: 'File not found' });
  }
});

app.get('*', (_req, res) => {
  res.sendFile(path.join(ROOT_DIR, 'public', 'index.html'));
});

app.listen(PORT, HOST, () => {
  console.log(`Bekode server listening on http://${HOST}:${PORT}`);
});
