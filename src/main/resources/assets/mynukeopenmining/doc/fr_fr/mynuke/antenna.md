# Antenne MyCoin

Un bloc pour acheter des ressources avec du MyCoin. Il se connecte à un [ordinateur](../general/computer.md) et apparaît comme le composant `mycoin_antenna`.

## Propriétés

- Consomme de l'énergie en permanence, et en plus à chaque commande. Sans énergie, elle ne fonctionne pas.
- Possède un inventaire **3x3**. Tous les objets commandés y arrivent.
- Les objets se récupèrent via l'interface (clic droit) ou avec un entonnoir depuis **n'importe quel côté**. On ne peut pas y insérer d'objets de l'extérieur.
- Le paiement est prélevé sur le compte du **propriétaire** : celui qui a posé l'antenne. Sans propriétaire, le premier joueur à faire un clic droit dessus le devient.

## Méthodes

- `kriptoshop_list()` - liste des articles, prix et numéros.
- `kriptoshop_buy(numéro, quantité)` - acheter un article.
- `mybalance([pseudo])` - solde MyCoin (celui du propriétaire sans pseudo).
- `kriptoshop_owner()` - pseudo du propriétaire.

Avant le prélèvement, le solde, la place dans l'inventaire et l'énergie sont vérifiés. Les articles et les prix se définissent dans la [configuration](economy.md).
