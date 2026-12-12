# Économie MyCoin

Le **MyCoin** est stocké dans le monde séparément pour chaque joueur et lié à son compte. Le solde s'obtient avec la méthode `mybalance` ou la commande `/mycoin`.

## Gagner

Posez un [rig de minage](mining_rig.md), installez des [cartes graphiques](gpu.md), branchez l'énergie et un [ordinateur](../general/computer.md), puis lancez `mining_start("Pseudo")`.

## Dépenser

L'[antenne](antenna.md) vend les articles de la liste de la boutique. L'administrateur définit la liste et les prix dans `config/mynukeopenmining.cfg`, section `shop`. Le numéro d'article est le numéro de la ligne.

Format d'une ligne : `objet[@méta]=prix à l'unité[|nom]`. Exemple : `minecraft:diamond=40`.

## Commandes de chat

- `/mycoin` ou `/mycoin balance [joueur]` - afficher un solde.
- `/mycoin item` - affiche le nom interne OpenComputers de l'objet en main et son effet dans le rig.
- `/mycoin give|take|set <joueur> <montant>` - réservé aux opérateurs.
