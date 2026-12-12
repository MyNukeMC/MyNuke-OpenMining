# API pour les programmeurs

En cas d'erreur, les méthodes renvoient `nil` et un message d'erreur. La langue du message se règle dans la configuration (`general.apiLanguage` : `en`, `ru`, `uk`, `de` ou `fr`).

## Rig de minage : composant mining_rig

- `mining_start(pseudo)` - démarrer le minage. Renvoie `true`.
- `mining_stop()` - arrêter. Renvoie `true` si le minage tournait.
- `mining_status()` - table : `running`, `player`, `powered`, `cardCount`, `powerPerTick`, `noise`, `coinsPerMinute`, `cards`.
- `mybalance([pseudo])` - solde. Sans pseudo, le mineur actuel.

Chaque entrée de `cards` : `slot`, `name`, `source` (`mynuke` ou `opencomputers`), `tier`, `coinsPerMinute`, `powerPerTick`, `noise`.

## Antenne : composant mycoin_antenna

- `kriptoshop_list()` - table des articles : `id`, `name`, `item`, `meta`, `price`.
- `kriptoshop_buy(numéro, quantité)` - achat. Renvoie `true` et la somme dépensée.
- `mybalance([pseudo])` - solde. Sans pseudo, le propriétaire de l'antenne.
- `kriptoshop_owner()` - pseudo du propriétaire.

## Exemple

- `local rig = require("component").mining_rig`
- `print(rig.mining_start("Steve"))`
- `local st = rig.mining_status()`
- `print(st.running, st.cardCount, st.coinsPerMinute)`
- `rig.mining_stop()`

Pour les achats : `local ant = require("component").mycoin_antenna`, puis `ant.kriptoshop_list()` et `ant.kriptoshop_buy(1, 5)`.
