# Rig de minage

Un bloc qui mine du MyCoin. Il accepte jusqu'à **8** [cartes graphiques](gpu.md) (clic droit sur le bloc pour ouvrir l'interface). Les cartes MyNuke comme les [cartes graphiques OpenComputers](gpu.md) sont acceptées.

Le bloc se connecte à un [ordinateur](../general/computer.md) directement ou par un [câble](../block/cable.md) et apparaît comme le composant `mining_rig`. Il a besoin d'énergie comme tout appareil OpenComputers.

## Fonctionnement

- Le rendement, la consommation d'énergie et le bruit sont **additionnés** pour toutes les cartes.
- Si l'énergie manque, rien n'est miné à cet instant.
- Les pièces minées vont sur le compte du joueur dont le pseudo a été donné au démarrage.
- Un rig en marche fait du bruit. Plus les cartes sont bruyantes, plus le son porte loin.
- Si le bloc est détruit, les cartes tombent.

## Méthodes

- `mining_start(pseudo)` - démarrer le minage pour un joueur.
- `mining_stop()` - arrêter le minage.
- `mining_status()` - état, cartes, consommation, bruit.
- `mybalance([pseudo])` - solde MyCoin.

Détails et exemples : [API](api.md).
