# REDESIGN_TASKS.md

Статус: `[ ]` не начато, `[/]` в работе, `[x]` сделано, `[!]` блокер

Цель: строгий плоский интерфейс **Bekode** в эстетике **Claude + Linear** (тёплый графит / тёплая бумага + терракотово-оранжевый `#D97757` / `#C15F3C`, радиусы `4 / 6 / 8 / 10 / 12 / 14 dp`, `elevation = 0.dp`, `1.dp` бордеры) без потери функций (ZIP, распаковка, просмотр архива, безопасное переименование, свойства/SHA-256, сортировка, скрытые файлы, Desktop Mode в браузере).

## Фаза 1 — Аудит
- [x] Инвентаризация файлов темы, чата, композера, редактора, файлов, браузера и настроек
- [x] Поиск захардкоженных цветов (`0B57D0`, `A8C7FA`), радиусов (`16..28.dp`, `CircleShape`), `MotionScheme.expressive()`, `bouncySpec`, `expressivePressFeedback`, `HarnessGlassModalBottomSheet`, `ExpressiveIconBadge`
- [x] Создание `REDESIGN_TASKS.md`

## Фаза 2 — Тема, палитра и радиусы (`style(theme): apply Claude palette and tighter radii`)
- [x] `ui/theme/Color.kt` — палитра Claude Dark (`#1A1917` / `#22211E` / `#2A2825` / `#D97757`) и Light (`#F7F5F0` / `#EFECE6` / `#FFFFFF` / `#C15F3C`), `StatusDark`/`StatusLight`
- [x] `ui/theme/Theme.kt`, `data/SettingsRepository.kt` — `themeMode = DARK`, `dynamicColor = false`, `ProgressBarStyle.FLAT`, `ChatDensity.COMPACT`, `CavemanIntensity.LITE` по умолчанию (ключи и миграции не тронуты; `PaletteColors.kt` уже ведёт `ThemePalette.BLUE` в `DarkColors`/`LightColors`)
- [x] `ui/theme/Shape.kt` — шкала `4 / 6 / 8 / 10 / 14 dp`
- [x] `ui/theme/Type.kt`, `Motion.kt`, `ui/chat/components/ChatAppearance.kt`, `data/ChatLayoutStyle.kt` — единый спокойный sans-serif (`GoogleSans` оставлен алиасом), плотные отступы, `tween(110..200)` вместо spring/bouncy

## Фаза 3 — Чат, карточки и композер (`style(chat): compact transcript, flat tool rows and clean composer`)
- [x] `Bubbles.kt` — плоский `UserBubble` (`RoundedCornerShape(10.dp)`, `BorderStroke(1.dp, outlineVariant)`, padding `11.dp x 8.dp`, без `expressivePressFeedback`), чипы `6.dp`
- [x] `ChatTurnIntro.kt` — отключён wordmark-интро (сразу вызывает `onFinished()` с нулевой высотой)
- [x] `LiveCodeCard.kt` — убраны glow/shimmer, diff-бейдж `4.dp`, code surface `8.dp`, компактные отступы
- [x] `InlineActivity.kt`, `ToolCallCard.kt`, `CodingCardKit.kt` — плоские строки `30.dp`, `RoundedCornerShape(6.dp/8.dp)`, `1.dp` бордеры, `bouncySpec()` переведён в `tween(150)`
- [x] `FloatingTaskPill.kt`, `PermissionModeButton.kt` — плоская панель `10.dp` / пилюля `6.dp`, `shadowElevation = 0.dp`, `BorderStroke(1.dp, outlineVariant)`
- [x] `RunTipCard.kt`, `CacheUsage.kt`, `StatusBars.kt` — скрыты советы и футер кэша (сигнатуры сохранены), компактная строка статуса без шиммера
- [x] `MessageComposer.kt` — плоский контейнер `12.dp` (внутреннее поле `10.dp`) с `1.dp` бордером и квадратно-скруглённой кнопкой отправки `32.dp / 8.dp`, чипы навыков `6.dp`
- [x] `MainHeader.kt`, `ProjectNavigationSidebar.kt` — компактный header `48.dp`, `SearchDepthControl` `6.dp`, панель инструментов сайдбара `8.dp` с `1.dp` бордером (добавлен недостающий `import androidx.compose.foundation.border`) и плитка `6.dp` вместо `Cookie9Sided`

## Фаза 4 — Файлы, редактор и браузер (`style(tools): compact flat UI for files, editor and web preview`)
- [x] `FilesScreen.kt` — стандартный `ModalBottomSheet` (`14.dp`) вместо `HarnessGlassModalBottomSheet`, `CircularProgressIndicator(24.dp)` вместо `LoadingIndicator(56.dp)`, плоские `18.dp` иконки вместо `ExpressiveIconBadge(36.dp)`, нижняя панель `12.dp`, баннер изменений `8.dp`, все диалоги (ZIP, распаковка, просмотр, переименование, свойства/SHA-256) в `10.dp` / поля `6.dp`; вся функциональность сохранена
- [x] `WorkspaceEditorScreen.kt`, `CodeEditorScreen.kt`, `WorkspaceToolsSheet.kt` — убрана обёртка `MotionScheme.expressive()`, листы `14.dp`, строки `6.dp / 42.dp`, поля поиска/фильтров `6.dp`, дифф-карточки `8.dp` с `1.dp` бордером
- [x] `WebPreviewSheet.kt` — бейдж счётчика `CollapsibleSection` сжат до `4.dp` с `1.dp` бордером; листы уже `14.dp`, переключатель «Версия для ПК» и история полностью сохранены

## Фаза 5 — Настройки и финальная проверка (`style(settings): flatten settings and final radii/color sweep`)
- [x] `SettingsScreen.kt` — из `AppearanceSection` скрыты `MotionBlurSection`, `CustomPaletteSection`, `ProgressBarStyleSection`, `HarnessCanvasSection`, `HarnessGlassSection` (бэкенд, БД и миграции не удалялись)
- [x] `SettingsHome.kt`, `SettingsExpressive.kt`, `SettingsExperience.kt` — `SettingsOuterCorner = 8.dp`, `SettingsInnerCorner = 2.dp`, `SettingsSegmentGap = 1.dp`, `SettingsShapes = 4/6/8/10/14 dp`, убраны `MotionScheme.expressive()` и press-морфинг углов/скейла, добавлен `1.dp` `outlineVariant` бордер, обновлены превью-свотчи тем на `#F7F5F0` / `#1A1917`, убрана неиспользуемая `val corner`
- [x] Статическая проверка: баланс `()[]{}` (с учётом комментариев, raw-строк, шаблонов `${...}` и `\uXXXX`), дубликаты импортов, недостающие импорты (`border` в `ProjectNavigationSidebar.kt`), сохранность всех вызовов ZIP/rename/duplicate/properties/sort/showHidden/Desktop Mode
- [x] Итоговый отчёт и чеклист для GitHub Actions / проверки на устройстве (сборка `./gradlew` в этом контейнере не запускалась)

## Оставлено сознательно (не блокирует)
- Мёртвый код после раннего `return` в `RunTipCard.kt` (`MotionScheme.expressive`) и `CacheUsage.kt` (`24.dp`) — оставлен для сохранения оригинальных сигнатур/структуры.
- Неиспользуемые импорты в отдельных изменённых файлах (`LiveCodeCard.kt`, `InlineActivity.kt`, `FilesScreen.kt` и т.п.) не ломают компиляцию Kotlin (только предупреждения).
- `ProjectNavigationSidebar.kt`: `expressivePressFeedback` и `RoundedCornerShape(32.dp)` внутри ветки `if (glass)` неактивны, так как glass отключён по умолчанию.
- `SettingsScreen.kt`: два `LoadingIndicator` вне `AppearanceSection` не затрагивались.
