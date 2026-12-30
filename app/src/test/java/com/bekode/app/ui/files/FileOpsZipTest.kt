package com.bekode.app.ui.files

import com.bekode.app.tools.ToolFailure
import com.bekode.app.workspace.FileFs
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class FileOpsZipTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun isZipArchiveNameRecognizesZipAndJarOnly() {
        assertTrue(FileOps.isZipArchiveName("backup.zip"))
        assertTrue(FileOps.isZipArchiveName("APP.JAR"))
        assertFalse(FileOps.isZipArchiveName("notes.tar.gz"))
        assertFalse(FileOps.isZipArchiveName("zip"))
    }

    @Test
    fun defaultExtractFolderNameStripsZipAndJar() {
        assertEquals("project", FileOps.defaultExtractFolderName("project.zip"))
        assertEquals("library", FileOps.defaultExtractFolderName("library.JAR"))
        assertEquals("extracted", FileOps.defaultExtractFolderName(".zip"))
    }

    @Test
    fun validateZipEntryPathNormalizesSafePaths() {
        assertEquals("src/main/Main.kt", FileOps.validateZipEntryPath("src/main/Main.kt"))
        assertEquals("dir/sub", FileOps.validateZipEntryPath("dir/sub/"))
        assertEquals("a/b.txt", FileOps.validateZipEntryPath("a\\b.txt"))
        assertEquals("", FileOps.validateZipEntryPath(""))
    }

    @Test
    fun validateZipEntryPathBlocksZipSlipAndAbsolutePaths() {
        val malicious = listOf(
            "../evil.txt",
            "dir/../../evil.txt",
            "..\\evil.txt",
            "/etc/passwd",
            "\\windows\\system32\\cmd.exe",
            "C:/evil.txt",
            "dir/./file.txt",
            "bad\u0000name.txt",
        )
        for (entry in malicious) {
            try {
                FileOps.validateZipEntryPath(entry)
                fail("Expected ToolFailure for malicious entry: $entry")
            } catch (_: ToolFailure) {
                // expected
            }
        }
    }

    @Test
    fun checkZipBombRejectsExcessiveEntriesSizeAndRatio() {
        try {
            FileOps.checkZipBomb(FileOps.MAX_ZIP_ENTRIES + 1, 0L, 10L, 10L)
            fail("Expected entry limit failure")
        } catch (_: ToolFailure) {
            // expected
        }
        try {
            FileOps.checkZipBomb(1, FileOps.MAX_ZIP_UNCOMPRESSED_BYTES + 1L, 100L, 100L)
            fail("Expected total size limit failure")
        } catch (_: ToolFailure) {
            // expected
        }
        try {
            FileOps.checkZipBomb(1, 2_000_000L, 100L, 2_000_000L)
            fail("Expected compression ratio failure")
        } catch (_: ToolFailure) {
            // expected
        }
    }

    @Test
    fun compressListAndExtractRoundTripExcludesHeavyFoldersWhenRequested() = runBlocking {
        val root = temp.newFolder("ws")
        val fs = FileFs(root)
        val project = File(root, "demo").apply { mkdirs() }
        File(project, "hello.txt").writeText("Hello Bekode")
        File(project, "node_modules").apply { mkdirs() }.resolve("pkg.js").writeText("big")
        File(project, ".git").apply { mkdirs() }.resolve("HEAD").writeText("ref")

        val destDir = fs.resolve(".")
        val compressed = FileOps.compressToZip(
            nodes = listOf(fs.resolve("demo")),
            destDir = destDir,
            archiveName = "demo",
            excludeHeavyFolders = true,
        )
        assertTrue(compressed.archive.name == "demo.zip")
        assertEquals(1, compressed.fileCount)

        val entries = FileOps.listZipEntries(compressed.archive)
        assertTrue(entries.any { it.name == "demo/hello.txt" })
        assertFalse(entries.any { it.name.contains("node_modules") })
        assertFalse(entries.any { it.name.contains(".git") })

        val extracted = FileOps.extractZip(compressed.archive, destDir, intoSubfolder = true)
        assertEquals(1, extracted.extractedFiles)
        assertEquals(
            "Hello Bekode",
            File(root, "demo (2)/demo/hello.txt").takeIf { it.exists() }?.readText()
                ?: File(root, "${extracted.targetDir.name}/demo/hello.txt").readText(),
        )
    }

    @Test
    fun extractZipRejectsZipSlipArchive() = runBlocking {
        val root = temp.newFolder("ws-slip")
        val fs = FileFs(root)
        val badZip = File(root, "slip.zip")
        ZipOutputStream(badZip.outputStream()).use { zos ->
            zos.putNextEntry(ZipEntry("../escape.txt"))
            zos.write("boom".toByteArray())
            zos.closeEntry()
        }
        try {
            FileOps.extractZip(fs.resolve("slip.zip"), fs.resolve("."), intoSubfolder = true)
            fail("Expected Zip Slip rejection")
        } catch (_: ToolFailure) {
            assertFalse(File(root.parentFile, "escape.txt").exists())
        }
    }
}
