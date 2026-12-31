# ANTIGRAVITY_REDESIGN_TASKS.md

Статус: `[ ]` не начато, `[/]` в работе, `[x]` сделано, `[!]` блокер

Цель: полный перевод **Bekode** в строгий стиль **Google Antigravity** (холодный графит `#121317` + фирменный синий `#3B8CEC` / `#537FC4`, без оранжевого/терракоты), жёсткие радиусы `4/6/8/10/14.dp`, тонкая глубина (`#121317 → #181A20 → #1F222A → #0E0F13` + top hairline highlight `White 5%`), `Icons.Outlined.*` без эмодзи и круглых бейджей, 2-строчный композер без двойной рамки, упрощённая шапка, компактные карточки `LiveCodeCard` / `PackageInstallCard` / `ThinkingBlock`.

## Фаза 1 — Аудит и план
- [x] Проанализированы скриншоты `442124.jpg` и `442125.jpg`
- [x] Найдена причина пустой чёрной коробки в `LiveCodeCard.kt:256` (`height(86.dp)`)
- [x] Проведён поиск эмодзи, `AutoAwesome`, `Cookie*`, `ExpressiveIconBadge` по UI и `tools/`
- [x] Создан `ANTIGRAVITY_REDESIGN_TASKS.md`

## Фаза 2 — Тема, палитра и глубина (`style(theme): switch to Antigravity blue palette, radii and depth`)
- [ ] `ui/theme/Color.kt` — Midnight Charcoal `#121317` / `#181A20` / `#1F222A` / `#0E0F13`, Antigravity Blue `#3B8CEC` / `#537FC4`, `#1C2A3F`, Light `#FDFDFE` / `#F4F6F9` / `#2B74D6`, `StatusDark`/`StatusLight`
- [ ] `ui/theme/Shape.kt` — `4 / 6 / 8 / 10 / 14 dp`
- [ ] `ui/theme/Type.kt` & `ui/chat/components/ChatAppearance.kt` — единый чистый sans-serif (`14.sp / 20.sp`) + `HarnessMono` (`12.5.sp / 17.sp`)
- [ ] `ui/theme/Theme.kt` — дефолты Dark, `dynamicColor = false`, `ProgressBarStyle.FLAT`, без glass/canvas/motion blur

## Фаза 3 — 2-строчный композер без двойной рамки (`refactor(ui): rebuild 2-row composer and fix double border`)
- [ ] `ui/chat/components/MessageComposer.kt` — одна внешняя рамка `14.dp`, `1.dp #2A2E38` (`#45474D` в фокусе), верхний hairline `White 5%`, `shadowElevation = 3.dp`, ноль бордера/фона у внутреннего `BasicTextField`
- [ ] Строка 1: поле ввода на всю ширину (`padding(14.dp, 10.dp)`, `minLines = 1, maxLines = 5`)
- [ ] Строка 2 (`38–40.dp`): слева чистый `+` (`Icons.Outlined.Add`, без круга/кольца контекста, перенести замок/разрешения в меню `+`), справа тихий `Icons.Outlined.Mic` и `32.dp` синяя кнопка `RoundedCornerShape(8.dp)` `#3B8CEC` (`ArrowUpward`/`Stop`)
- [ ] Под композером: тихая строка `11.sp #6C727F` с моделью и уровнем размышлений (тап → пикер модели)
- [ ] `ChatScreen.kt`: лёгкий скролл-градиент (`16–20.dp`) под шапкой и над композером + скрытие дубля `Установка окружения Linux` над композером

## Фаза 4 — Шапка, иконки и удаление эмодзи (`refactor(ui): simplify header, replace icons and drop emojis`)
- [ ] `ui/chat/components/MainHeader.kt` (`48.dp`) — убрать бейдж `[On]` и иконку GitHub; оставить `≡`, название (`maxLines = 1`), справа макс. 2 иконки (файлы/новый чат и `⋮`)
- [ ] Вычистить `AutoAwesome` / `Sparkles` из `ChatActivity.kt`, `StatusBars.kt`, `ToolCallCard.kt`, `QuestionCard.kt`, `GoalSheet.kt` (где безопасно)
- [ ] Убрать оставшиеся UI-эмодзи (`EnvStatusTool.kt`, `SlashCommands.kt` только если безопасно для логики; не трогать парсеры вроде `ResponseTableData.kt`)
- [ ] `ui/chat/components/Bubbles.kt` — пузырь пользователя `10.dp`, `#1F222A`, `1.dp #2A2E38`

## Фаза 5 — Компактные карточки (`refactor(ui): flatten live code and install cards`)
- [ ] `ui/chat/components/CodingCardKit.kt` — заменить `MorphingStatusBadge` (Cookie9Sided) на чистую точку `6.dp` / `16.dp` outlined-иконку без круглого фона
- [ ] `ui/chat/components/LiveCodeCard.kt` — свёрнутый вид `~30.dp`, убрать пустую чёрную высоту `86.dp`, код-блок `#0E0F13` с `padding(8.dp)`
- [ ] `ui/chat/components/PackageInstallCard.kt` — плоский блок `8.dp`, без круглой иконки, тонкий прогресс `2.dp #3B8CEC`, заголовок + `65/68 · 95%` в 1–2 плотные строки
- [ ] `ui/chat/components/ChatActivity.kt` / `ThinkingBlock.kt` — тихая строка `Мысли · 0s · 23 токена ▸` без `AutoAwesome` и круглых подложек

## Итог — Проверка
- [ ] Статическая проверка баланса `()[]{}`, импортов, `R.string.*` / `Icons.*` и сохранности всех функций (ZIP, Desktop Mode, очереди, Shizuku, MCP)
- [ ] Краткий отчёт на русском с чеклистом для GitHub Actions и проверки на телефоне
