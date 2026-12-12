# Grafikkarten zum Mining

Die Karten bestimmen **Ertrag**, **Stromverbrauch** und **Lärm** eines [Mining-Rigs](mining_rig.md).

## MyNuke-Karten (Stufen 1-5)

Herstellbar aus gewöhnlichen Materialien. Jede Karte benötigt im Rezept die vorherige Stufe.

- Stufe 1: 0,5 MyCoin/Min., 1 Energie/Tick, Lärm 1
- Stufe 2: 1,5 MyCoin/Min., 2,5 Energie/Tick, Lärm 2
- Stufe 3: 4 MyCoin/Min., 6 Energie/Tick, Lärm 4
- Stufe 4: 10 MyCoin/Min., 14 Energie/Tick, Lärm 7
- Stufe 5: 25 MyCoin/Min., 30 Energie/Tick, Lärm 10

Das sind Standardwerte, die in der Konfiguration geändert werden können.

## OpenComputers-Grafikkarten

Auch normale [Grafikkarten](../item/graphicscard1.md) und APUs aus OpenComputers können ins Rig eingesetzt werden. Sie wirken wie die passende MyNuke-Stufe:

- Grafikkarte (Stufe 1): wie eine Karte der Stufe 2
- Grafikkarte (Stufe 2): wie eine Karte der Stufe 3
- Grafikkarte (Stufe 3): wie eine Karte der Stufe 4
- APU (Stufe 2): wie eine Karte der Stufe 3
- APU (Stufe 3): wie eine Karte der Stufe 4

Die Zuordnung ist einstellbar (Abschnitt `compat`). Der Tooltip einer OpenComputers-Karte zeigt, welcher Stufe sie entspricht. Den internen Namen des Gegenstands in der Hand zeigt der Befehl `/mycoin item`.
