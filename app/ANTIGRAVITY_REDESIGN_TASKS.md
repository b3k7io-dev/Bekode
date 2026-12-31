# Bekode — Google Antigravity Redesign Tasks

## Фаза 1: Аудит и план задач
- [x] Сверить скриншоты (`442124.jpg` vs референсы Antigravity: чат, список сессий, настройки)
- [x] Аудит эмодзи, `AutoAwesome`, `Cookie*`, `ic_brain`, двойной рамки композера и пустого блока `LiveCodeCard`
- [x] Создать `ANTIGRAVITY_REDESIGN_TASKS.md`

## Фаза 2: Палитра Antigravity, радиусы и глубина
- [x] `Color.kt`: Midnight Charcoal (`#121317` / `#181A20` / `#1F222A` / `#0E0F13`), Antigravity Blue (`#3B8CEC` / `#537FC4` / `#1C2A3F`), Cool White Light, `StatusDark`/`StatusLight`, `Modifier.topHairline()`
- [x] `Shape.kt`: строгая шкала радиусов `4 / 6 / 8 / 10 / 14 dp`
- [x] `Type.kt` / `ChatAppearance.kt` / `Theme.kt`: `lineHeight = 20.sp`, фон окна `background` (`#121317`), дефолт `ThemeMode.DARK`

## Фаза 3: 2-строчный композер без двойной рамки
- [x] `MessageComposer.kt`: убрана внутренняя рамка у `BasicTextField` (исправлен баг двойной рамки)
- [x] `MessageComposer.kt`: единый внешний контейнер `14.dp`, `surfaceContainerLow` (`#181A20`), `1.dp` рамка (`outlineVariant` / `outline`), `shadowElevation = 3.dp`, `topHairline()`
- [x] `MessageComposer.kt`: 2-строчная компоновка (Row 1 — чистое поле ввода, Row 2 `40.dp` — `+` без кольца, компактная кнопка прав, `ImprovePrompt` с `EditNote`, `32.dp` `RoundedCornerShape(8.dp)` send/stop)
- [x] `PermissionModeButton.kt`: спокойная ghost-иконка без цветной подложки
- [x] `ChatScreen.kt`: скрытие дублирующего `AgentStatusBar` во время `pkg_install` / `android_sdk_install` и тихая строка `модель · thinking` под композером (тап открывает выбор модели)

## Фаза 4: Шапка, настройки, иконки и эмодзи
- [x] `MainHeader.kt`: фон `background` (`#121317`), убраны бейдж `[On]` и иконка GitHub из верхней панели (оставлены `≡`, заголовок, файлы/поиск и `⋮`); меню `Thinking` и `GitHub` полностью сохранены внутри `⋮`
- [x] `SettingsHome.kt`: свотчи тем `#FDFDFE` / `#121317`, `EditNote` вместо `AutoAwesome`
- [x] `SettingsExpressive.kt`: сгруппированные карточки `12.dp`, убраны `SettingsMorphBadge`-«печеньки» в строках навигации, приглушённые заголовки секций по референсу Antigravity Settings
- [x] `StatusBars.kt`: `background` и замена `LogoShape.Sparkles` на `Monogram`/`Code`
- [x] `QuestionCard.kt` / `ToolCallCard.kt`: убраны `AutoAwesome` и `Cookie6Sided`
- [x] `EnvStatusTool.kt` / `FilesScreen.kt`: убраны `✓` и `⚠` из UI/статус-строк

## Фаза 5: Компактные карточки LiveCode, Install и Thinking
- [x] `CodingCardKit.kt`: `MorphingStatusBadge` заменён на спокойную точку статуса `6.dp` без вращающихся полигонов и круглых бейджей (убран последний `Cookie9Sided`)
- [x] `LiveCodeCard.kt`: убран фиксированный `.height(86.dp)` в `LiveCodeTail` (исправлена пустая чёрная коробка над `+ print("Hello, World!")`), уплотнён заголовок, recessed-блок кода `#0E0F13` с `1.dp` рамкой, убран spring-kick у счётчика строк
- [x] `PackageInstallCard.kt`: плоская карточка `8.dp`, точка `6.dp` вместо коробки `32.dp`, 1–2 плотные строки (`65/68 · 95%`), тонкий `2.dp` прогресс-бар `#3B8CEC`, `Icons.Outlined.*`
- [x] `ChatActivity.kt`: тихая точка `5.dp` вместо `ic_brain` в заголовке мысли

## Проверка
- [x] Ручная/скриптовая проверка синтаксиса Kotlin (скобки, строки, шаблоны, дубли импортов) по всем 20 затронутым файлам — синтаксических ошибок нет
- [x] Проверка отсутствия старых hex-кодов, `AutoAwesome` и `Cookie9Sided`/`Cookie6Sided` в переработанных файлах
- [ ] Сборка `./gradlew :app:assembleDebug` и `:app:testDebugUnitTest` — **не запускалась** в этом контейнере (прогнать в GitHub Actions)
