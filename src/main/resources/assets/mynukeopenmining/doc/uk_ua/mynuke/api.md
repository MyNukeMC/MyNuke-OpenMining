# API для програмістів

У разі помилки методи повертають `nil` і текст помилки. Мова тексту задається в конфігурації (`general.apiLanguage`: `en`, `ru`, `uk`, `de` або `fr`).

## Майнінг-риг: компонент mining_rig

- `mining_start(нік)` — запуск майнінгу. Повертає `true`.
- `mining_stop()` — зупинка. Повертає `true`, якщо майнінг був запущений.
- `mining_status()` — таблиця: `running`, `player`, `powered`, `cardCount`, `powerPerTick`, `noise`, `coinsPerMinute`, `cards`.
- `mybalance([нік])` — баланс. Без ніка береться поточний майнер.

Кожен запис у `cards`: `slot`, `name`, `source` (`mynuke` або `opencomputers`), `tier`, `coinsPerMinute`, `powerPerTick`, `noise`.

## Антена: компонент mycoin_antenna

- `kriptoshop_list()` — таблиця товарів: `id`, `name`, `item`, `meta`, `price`.
- `kriptoshop_buy(номер, кількість)` — купівля. Повертає `true` і витрачену суму.
- `mybalance([нік])` — баланс. Без ніка береться власник антени.
- `kriptoshop_owner()` — нік власника.

## Приклад

- `local rig = require("component").mining_rig`
- `print(rig.mining_start("Steve"))`
- `local st = rig.mining_status()`
- `print(st.running, st.cardCount, st.coinsPerMinute)`
- `rig.mining_stop()`

Для покупок: `local ant = require("component").mycoin_antenna`, потім `ant.kriptoshop_list()` і `ant.kriptoshop_buy(1, 5)`.
