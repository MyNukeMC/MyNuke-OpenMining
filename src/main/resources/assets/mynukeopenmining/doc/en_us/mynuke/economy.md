# MyCoin economy

**MyCoin** is stored in the world separately for every player and is bound to their account. Check the balance with the `mybalance` method or the `/mycoin` command.

## Earning

Place a [mining rig](mining_rig.md), install [graphics cards](gpu.md), connect power and a [computer](../general/computer.md) and run `mining_start("Name")`.

## Spending

The [antenna](antenna.md) sells goods from the shop list. The administrator sets the list and prices in `config/mynukeopenmining.cfg`, section `shop`. The item number equals the line number.

Line format: `item[@meta]=price per piece[|name]`. Example: `minecraft:diamond=40`.

## Chat commands

- `/mycoin` or `/mycoin balance [player]` - show a balance.
- `/mycoin item` - show the internal OpenComputers name of the held item and how it works in the rig.
- `/mycoin give|take|set <player> <amount>` - operators only.
