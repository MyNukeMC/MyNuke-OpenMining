# API für Programmierer

Bei Fehlern geben die Methoden `nil` und eine Fehlermeldung zurück. Die Sprache der Meldung wird in der Konfiguration eingestellt (`general.apiLanguage`: `en`, `ru`, `uk`, `de` oder `fr`).

## Mining-Rig: Komponente mining_rig

- `mining_start(Name)` - Mining starten. Gibt `true` zurück.
- `mining_stop()` - stoppen. Gibt `true` zurück, wenn das Mining lief.
- `mining_status()` - Tabelle: `running`, `player`, `powered`, `cardCount`, `powerPerTick`, `noise`, `coinsPerMinute`, `cards`.
- `mybalance([Name])` - Guthaben. Ohne Name der aktuelle Miner.

Jeder Eintrag in `cards`: `slot`, `name`, `source` (`mynuke` oder `opencomputers`), `tier`, `coinsPerMinute`, `powerPerTick`, `noise`.

## Antenne: Komponente mycoin_antenna

- `kriptoshop_list()` - Tabelle der Waren: `id`, `name`, `item`, `meta`, `price`.
- `kriptoshop_buy(Nummer, Anzahl)` - Kauf. Gibt `true` und den ausgegebenen Betrag zurück.
- `mybalance([Name])` - Guthaben. Ohne Name der Besitzer der Antenne.
- `kriptoshop_owner()` - Name des Besitzers.

## Beispiel

- `local rig = require("component").mining_rig`
- `print(rig.mining_start("Steve"))`
- `local st = rig.mining_status()`
- `print(st.running, st.cardCount, st.coinsPerMinute)`
- `rig.mining_stop()`

Für Käufe: `local ant = require("component").mycoin_antenna`, dann `ant.kriptoshop_list()` und `ant.kriptoshop_buy(1, 5)`.
