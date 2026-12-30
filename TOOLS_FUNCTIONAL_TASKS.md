# TOOLS_FUNCTIONAL_TASKS.md

Статус: `[ ]` не начато, `[/]` в работе, `[x]` сделано, `[!]` блокер

## Фаза 1 — Аудит
- [x] Аудит `FileOps.kt`, `FsNode` (`WorkspaceFs.kt`), `FilesScreen.kt`
- [x] Аудит `BrowserController.kt` и `WebPreviewSheet.kt`
- [x] Проверка наличия `app/src/main/res/values/strings.xml`, `.git` и `app/src/test`
  - Примечание: в снимке репозитория отсутствуют `app/src/main/res/values/strings.xml` (есть только `drawable-nodpi`), `.git` и папка `app/src/test/java/com/bekode/app/`. Несуществующие `R.string.*` не создаём; новые тексты UI добавлены явными строками (перечислены в отчёте для переноса в `strings.xml`), unit-тесты созданы в `app/src/test/java/com/bekode/app/ui/files/`.

## Фаза 2 — ZIP сжатие и безопасная распаковка (`feat(files): add zip compress and safe extract`)
- [x] `FileOps.compressToZip` (один элемент и мультивыбор, исключение `.git`/`node_modules`, прогресс, удаление недописанного `.zip` при ошибке/отмене)
- [x] `FileOps.listZipEntries` (просмотр содержимого `.zip`/`.jar` без распаковки)
- [x] `FileOps.extractZip` (защита от Zip Slip, лимиты объёма/записей от zip-бомбы, подпапка или текущая папка, `uniqueChildName`, очистка созданной подпапки при ошибке/отмене)
- [x] UI в `FilesScreen.kt` (диалоги сжатия, распаковки, просмотра содержимого, кнопка в мультивыборе, обновление прогресса на Main-потоке)
- [x] Unit-тесты в `app/src/test/java/com/bekode/app/ui/files/FileOpsZipTest.kt`

## Фаза 3 — Безопасное переименование и базовые утилиты (`feat(files): improve rename validation and utilities`)
- [x] Общая валидация имён (`FileNameRules`: запрет `/`, `\`, `\0`, `.`, `..`, пустых/пробельных имён, trim, смена расширения)
- [x] Умное выделение имени в `NameDialog` (до последней точки для файлов с расширением, всё для папок и dotfiles без расширения)
- [x] Безопасное переименование `FileOps.rename` (включая смену регистра через промежуточное имя на case-insensitive ФС)
- [x] Дублирование файла/папки (`copy` + `uniqueChildName`)
- [x] Копирование пути (относительный и абсолютный через `realFileOrNull`)
- [x] Диалог свойств (путь, размер / подсчёт для папок в `Dispatchers.IO`, дата изменения, MIME-тип, SHA-256 с копированием)
- [x] Сортировка (имя A–Z / Z–A, дата, размер; папки сверху; сохранение выбора)
- [x] Показать/скрыть скрытые файлы (`.env`, `.gitignore`, `.github` и т.д.)
- [x] Unit-тесты валидации в `app/src/test/java/com/bekode/app/ui/files/FileNameRulesTest.kt`

## Фаза 4 — Переключатель «Версия для ПК / Мобильная версия» (`feat(browser): add working desktop mode toggle`)
- [x] `desktopMode: StateFlow<Boolean>` и `setDesktopMode(enabled: Boolean)` в `BrowserController.kt`
- [x] Однократное сохранение `defaultMobileUserAgent` (без дублирования `AndroidHarnessAgent/1.0`)
- [x] Desktop Chrome UA + настройки масштаба/зума + аккуратная JS-инъекция `<meta name="viewport" content="width=1280">`
- [x] Сохранение режима при `bindActiveWebView` / `adoptWebView` и автоперезагрузка текущей страницы
- [x] Пункт «Версия для ПК» (с отметкой вкл/выкл) в меню `⋮` `WebPreviewSheet.kt` (включая корректный возврат мобильного UA в fallback-режиме без `BrowserController`)

## Итог
- [x] Статическая ручная проверка imports, типов, nullability, `FsNode`, `R.string.*`, синтаксиса (JDK/Gradle в контейнере отсутствуют — сборка и тесты НЕ запускались)
- [x] Сводка изменённых файлов, новых строк UI и чеклист для GitHub Actions / проверки на устройстве
- [ ] Прогон `./gradlew :app:assembleDebug` и `./gradlew :app:testDebugUnitTest` в GitHub Actions и ручная проверка на устройстве
