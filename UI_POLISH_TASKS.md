# Bekode UI Polish Tasks

## Фаза 1: Аудит и планирование
- [x] Найти все ссылки на `ThemePalette`, `PaletteColors`, `customPalette`, `ThemeColorSection`
- [x] Найти все ссылки на `glassChrome`, `harnessGlassBar`, `liquidGlass`, `borderBrush`
- [x] Найти правые кнопки в `MainHeader.kt` и секции настроек (`SettingsHome.kt`, `SettingsExpressive.kt`, `SettingsScreen.kt`)
- [x] Проверить наличие строковых ресурсов (`app/src/main/res/values*` отсутствует в снапшоте — новые `R.string.*` не добавлялись)

## Фаза 2: Градиентный фон и 5 фиксированных палитр
- [x] Обновить `data/ThemePalette.kt`: 5 значений (`BLUE`, `MONOCHROME`, `RED`, `GREEN`, `YELLOW`) + безопасный `fromStored()` для всех 11 старых палитр
- [x] Обновить `ui/theme/Color.kt` (`#0F1115` Dark, `#F6F8FB` Light, `#2B74D6` Light Blue, спокойный AMOLED)
- [x] Обновить `ui/theme/PaletteColors.kt` (5 фиксированных палитр, проверенный контраст `onPrimary`)
- [x] Добавить мягкий тонированный градиентный фон в `ui/theme/Theme.kt` + `ui/theme/HarnessGlass.kt`, сделать `ChatScreen.kt` прозрачным к нему
- [x] Обновить `ui/settings/ThemeColorSection.kt` (компактный ряд из 5 свотчей)
- [x] Обновить ссылки в `androidTest/.../ThemeColorDeviceTest.kt`

## Фаза 3: Убрать псевдо-liquid-glass обводки и объединить кнопки шапки
- [x] Смягчить/убрать резкие обводки в `ui/theme/HarnessGlass.kt` и `ui/common/LiquidGlass.kt`
- [x] Проверить `HarnessGlassDialogs.kt`, `HarnessGlassSheets.kt` (наследуют смягчённый `harnessGlassOverlay`)
- [x] Обновить `ui/chat/components/MainHeader.kt`: объединить `📁`, `GitHub`, `⋮` в единую компактную группу `RoundedCornerShape(12.dp)` с разделителями `0.5.dp`, успокоить `≡` и бейдж
- [x] Обновить `ui/chat/components/MessageComposer.kt` и карточки ленты (`CodingCardKit.kt`, `ChatActivity.kt`, `ToolCallCard.kt`)

## Фаза 4: Чистка настроек и контраст
- [x] Успокоить рамки и разделители в `ui/settings/SettingsExpressive.kt` (`settingsPanelBorder`, `SettingsGroup`, `Switch` с `onPrimary` thumb)
- [x] Поправить `ThemeChoice` в `ui/settings/SettingsHome.kt` и отступы/разделители в `ui/settings/SettingsScreen.kt`
- [x] Подтвердить, что кастомный генератор палитр (`CustomPaletteSection`) не подключён в UI настроек

## Финальная проверка
- [x] 0 ссылок на удалённые `ThemePalette.*` во всём `app/src`
- [x] Баланс скобок, импорты, `com.bekode.*` проверены на всех 17 изменённых файлах
- [x] Все `R.string.*` в `ThemeColorSection.kt` — только существующие ключи
- [ ] Сборка и проверка в GitHub Actions / на телефоне (выполнить вручную — `gradle` и `git` в контейнере недоступны)
