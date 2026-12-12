# Mining Rig

A block that mines MyCoin. It holds up to **8** [graphics cards](gpu.md) (right-click the block to open its interface). Both MyNuke cards and [OpenComputers graphics cards](gpu.md) are accepted.

The block connects to a [computer](../general/computer.md) directly or via [cable](../block/cable.md) and shows up as the `mining_rig` component. It needs power like any other OpenComputers device.

## How it works

- Income, power usage and noise are **summed** over all cards.
- If there is not enough power, nothing is mined at that moment.
- Mined coins go to the account of the player whose name was given at start.
- A running rig is noisy. The louder the cards, the farther the sound carries.
- When the block is broken, the cards drop.

## Methods

- `mining_start(nick)` - start mining for a player.
- `mining_stop()` - stop mining.
- `mining_status()` - state, cards, power usage, noise.
- `mybalance([nick])` - MyCoin balance.

Details and examples: [API](api.md).
