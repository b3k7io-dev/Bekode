# STRUCTURE_REDESIGN_TASKS

Redesign of Bekode UI structure, geometry, typography, icons and depth.
Colors are NOT touched.

Status legend: [ ] not started, [/] in progress, [x] done & verified, [!] blocker.

## Phase 1 — Discovery (grep, task list)
- [x] 1.1 Create this task list
- [x] 1.2 Grep MessageComposer.kt for borders / double frame / PermissionModeButton / AutoAwesome
- [x] 1.3 Grep MainHeader.kt for elements to remove (GitHub badge, On badge, duplicate toggles)
- [x] 1.4 Grep LiveCodeCard.kt / PackageInstallCard.kt / ThinkingBlock.kt / InlineActivity.kt
- [x] 1.5 Grep Type.kt / ChatAppearance.kt for serif / mono / scale
- [x] 1.6 Find emojis in UI chrome (ui/, res/values) and AutoAwesome/Psychology usages
- [x] 1.7 Commit discovery notes
- [ ] 1.2 Grep MessageComposer.kt for borders / double frame / PermissionModeButton / AutoAwesome
- [ ] 1.3 Grep MainHeader.kt for elements to remove (GitHub badge, On badge, duplicate toggles)
- [ ] 1.4 Grep LiveCodeCard.kt / PackageInstallCard.kt / ThinkingBlock.kt / InlineActivity.kt
- [ ] 1.5 Grep Type.kt / ChatAppearance.kt for serif / mono / scale
- [ ] 1.6 Find emojis in UI chrome (ui/, res/values) and AutoAwesome/Psychology usages
- [ ] 1.7 Commit discovery notes

## Phase 2 — Composer rebuild (2 rows, fix double border, depth)
- [x] 2.1 Outer container: 1.dp neutral border (outlineVariant, NOT orange), 14.dp radius; focus -> outline (BorderStrong)
- [ ] 2.2 Inner text field: zero borders / bg / outline
- [ ] 2.3 Row 1: text field full width, padding 14/10, minLines 1 maxLines 5
- [ ] 2.4 Row 2 (38-40.dp): left Icons.Outlined.Add (no circle/ring) opening menu (attachments, photo, files, PermissionMode, context counter, improve prompt); right Icons.Outlined.Mic + 32.dp rounded-square send/stop button (RoundedCornerShape 8dp, primary fill, ArrowUpward/Stop)
- [ ] 2.5 Remove PermissionModeButton from main input row
- [ ] 2.6 Quiet 11.sp TextMuted line below composer: model + thinking level, tap opens model picker
- [ ] 2.7 Shadow elevation 2-4.dp on composer + scroll fade 16-20.dp above composer
- [ ] 2.8 Commit Phase 2 + assembleDebug

## Phase 3 — Header simplify, icons, emojis
- [ ] 3.1 MainHeader: max 4 elements in 48.dp row (menu icon, chat/model name, <=2 right icons, overflow)
- [ ] 3.2 Move GitHub/Undo/Context/Search/Thinking into overflow menu
- [ ] 3.3 Replace AutoAwesome/brain/colored circles with Icons.Outlined.* (18.dp toolbar, 15-16.dp compact), no colored round backgrounds
- [ ] 3.4 Statuses use 6.dp dot or KeyboardArrowRight/Down
- [ ] 3.5 Remove emojis from UI chrome (titles, statuses, buttons, menus, empty states, notifications)
- [ ] 3.6 Commit Phase 3 + assembleDebug

## Phase 4 — Flatten cards + serif prose
- [ ] 4.1 LiveCodeCard: remove big dark circle + empty black box; collapsed ~30.dp row "● Edit hello.py +1 ▸"; expanded compact code block padding 8.dp, code bg #151412
- [ ] 4.2 PackageInstallCard: remove terminal circle; compact block padding 12/10, radius 8, 1.dp BorderSubtle; 2.dp progress bar; title + "65/68 · 95%" in 1-2 dense lines
- [ ] 4.3 ThinkingBlock/InlineActivity: remove AutoAwesome; quiet 12.sp TextMuted "Мысли · 0s · 23 токена ▸"; group consecutive thoughts/reads/edits
- [ ] 4.4 Remove duplicate progress line above composer when card visible
- [x] 4.5 Type.kt: added HarnessSerif alias (FontFamily.Serif) for assistant prose; UI chrome stays SansSerif; code/diff/paths/SHA HarnessMono 12.5/17
- [x] 4.6 ChatAppearance.kt: assistant prose (bodyLarge) uses FontFamily.Serif, 15.sp, lineHeight 22.sp, letterSpacing 0
- [ ] 4.6 ChatAppearance.kt: apply serif prose style
- [ ] 4.7 Depth: tonal surface steps #1A1917 -> #22211E -> #2A2825 -> #151412; hairline highlight Color.White.copy(0.05f) top edge on composer/modal/active cards; soft shadow 2-4.dp only on floating layers; scroll fade
- [ ] 4.8 Commit Phase 4 + assembleDebug + testDebugUnitTest

## Phase 5 — Final report
- [ ] 5.1 Build verification summary
- [ ] 5.2 Manual checklist for device testing
