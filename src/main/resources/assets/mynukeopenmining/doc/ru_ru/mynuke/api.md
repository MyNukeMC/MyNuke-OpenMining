# API для программистов

При ошибке методы возвращают `nil` и текст ошибки. Язык текста задаётся в конфигурации (`general.apiLanguage`: `en` или `ru`).

## Майнинг риг: компонент mining_rig

- `mining_start(ник)` — запуск майнинга. Возвращает `true`.
- `mining_stop()` — остановка. Возвращает `true`, если майнинг был запущен.
- `mining_status()` — таблица: `running`, `player`, `powered`, `cardCount`, `powerPerTick`, `noise`, `coinsPerMinute`, `cards`.
- `mybalance([ник])` — баланс. Без ника берётся текущий майнер.

Каждая запись в `cards`: `slot`, `name`, `source` (`mynuke` или `opencomputers`), `tier`, `coinsPerMinute`, `powerPerTick`, `noise`.

## Антенна: компонент mycoin_antenna

- `kriptoshop_list()` — таблица товаров: `id`, `name`, `item`, `meta`, `price`.
- `kriptoshop_buy(номер, количество)` — покупка. Возвращает `true` и потраченную сумму.
- `mybalance([ник])` — баланс. Без ника берётся владелец антенны.
- `kriptoshop_owner()` — ник владельца.

## Пример

- `local rig = require("component").mining_rig`
- `print(rig.mining_start("Steve"))`
- `local st = rig.mining_status()`
- `print(st.running, st.cardCount, st.coinsPerMinute)`
- `rig.mining_stop()`

Для покупок: `local ant = require("component").mycoin_antenna`, затем `ant.kriptoshop_list()` и `ant.kriptoshop_buy(1, 5)`.
