# API for programmers

On errors, methods return `nil` and an error message. The message language is set in the configuration (`general.apiLanguage`: `en` or `ru`).

## Mining rig: component mining_rig

- `mining_start(nick)` - start mining. Returns `true`.
- `mining_stop()` - stop. Returns `true` if mining was running.
- `mining_status()` - table: `running`, `player`, `powered`, `cardCount`, `powerPerTick`, `noise`, `coinsPerMinute`, `cards`.
- `mybalance([nick])` - balance. Defaults to the current miner.

Every entry in `cards`: `slot`, `name`, `source` (`mynuke` or `opencomputers`), `tier`, `coinsPerMinute`, `powerPerTick`, `noise`.

## Antenna: component mycoin_antenna

- `kriptoshop_list()` - table of goods: `id`, `name`, `item`, `meta`, `price`.
- `kriptoshop_buy(number, count)` - purchase. Returns `true` and the amount spent.
- `mybalance([nick])` - balance. Defaults to the antenna owner.
- `kriptoshop_owner()` - the owner's name.

## Example

- `local rig = require("component").mining_rig`
- `print(rig.mining_start("Steve"))`
- `local st = rig.mining_status()`
- `print(st.running, st.cardCount, st.coinsPerMinute)`
- `rig.mining_stop()`

For purchases: `local ant = require("component").mycoin_antenna`, then `ant.kriptoshop_list()` and `ant.kriptoshop_buy(1, 5)`.
