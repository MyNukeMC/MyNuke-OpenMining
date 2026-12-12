# Mining graphics cards

Cards determine the **income**, **power usage** and **noise** of a [mining rig](mining_rig.md).

## MyNuke cards (tiers 1-5)

Crafted from ordinary materials. Each card uses the previous tier in its recipe.

- Tier 1: 0.5 MyCoin/min, 1 energy/tick, noise 1
- Tier 2: 1.5 MyCoin/min, 2.5 energy/tick, noise 2
- Tier 3: 4 MyCoin/min, 6 energy/tick, noise 4
- Tier 4: 10 MyCoin/min, 14 energy/tick, noise 7
- Tier 5: 25 MyCoin/min, 30 energy/tick, noise 10

These are defaults and can be changed in the configuration.

## OpenComputers graphics cards

Regular OpenComputers [graphics cards](../item/graphicscard1.md) and APUs can be placed in the rig too. They act as the matching MyNuke card tier:

- Graphics card (tier 1): like a tier 2 card
- Graphics card (tier 2): like a tier 3 card
- Graphics card (tier 3): like a tier 4 card
- APU (tier 2): like a tier 3 card
- APU (tier 3): like a tier 4 card

The mapping is configurable (section `compat`). The tooltip of an OpenComputers card shows which tier it equals. The internal name of the item in your hand is shown by the `/mycoin item` command.
