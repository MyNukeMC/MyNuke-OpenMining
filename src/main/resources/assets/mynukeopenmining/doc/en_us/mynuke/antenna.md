# MyCoin Antenna

A block for buying resources with MyCoin. It connects to a [computer](../general/computer.md) and shows up as the `mycoin_antenna` component.

## Properties

- Uses power continuously and additionally for every order. It does not work without power.
- Has a **3x3** inventory. All ordered items end up there.
- Items can be taken via the interface (right-click) or with a hopper from **any side**. Items cannot be inserted from outside.
- Payment is taken from the account of the **owner**: whoever placed the antenna. If it has no owner, the first player to right-click it becomes the owner.

## Methods

- `kriptoshop_list()` - list of goods, prices and numbers.
- `kriptoshop_buy(number, count)` - buy an item.
- `mybalance([nick])` - MyCoin balance (the owner's if no nick is given).
- `kriptoshop_owner()` - the owner's name.

Before paying, the balance, inventory space and energy are checked. The goods and prices are set in the [configuration](economy.md).
