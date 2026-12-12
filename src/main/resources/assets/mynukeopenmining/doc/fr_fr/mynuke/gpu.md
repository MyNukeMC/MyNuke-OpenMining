# Cartes graphiques de minage

Les cartes déterminent le **rendement**, la **consommation d'énergie** et le **bruit** d'un [rig de minage](mining_rig.md).

## Cartes MyNuke (niveaux 1 à 5)

Fabriquées avec des matériaux ordinaires. Chaque carte utilise le niveau précédent dans sa recette.

- Niveau 1 : 0,5 MyCoin/min, 1 énergie/tick, bruit 1
- Niveau 2 : 1,5 MyCoin/min, 2,5 énergie/tick, bruit 2
- Niveau 3 : 4 MyCoin/min, 6 énergie/tick, bruit 4
- Niveau 4 : 10 MyCoin/min, 14 énergie/tick, bruit 7
- Niveau 5 : 25 MyCoin/min, 30 énergie/tick, bruit 10

Ce sont les valeurs par défaut, modifiables dans la configuration.

## Cartes graphiques OpenComputers

Les [cartes graphiques](../item/graphicscard1.md) et APU ordinaires d'OpenComputers peuvent aussi être placés dans le rig. Ils agissent comme le niveau MyNuke correspondant :

- Carte graphique (niveau 1) : comme une carte de niveau 2
- Carte graphique (niveau 2) : comme une carte de niveau 3
- Carte graphique (niveau 3) : comme une carte de niveau 4
- APU (niveau 2) : comme une carte de niveau 3
- APU (niveau 3) : comme une carte de niveau 4

La correspondance est configurable (section `compat`). L'infobulle d'une carte OpenComputers indique à quel niveau elle équivaut. Le nom interne de l'objet tenu en main s'obtient avec la commande `/mycoin item`.
