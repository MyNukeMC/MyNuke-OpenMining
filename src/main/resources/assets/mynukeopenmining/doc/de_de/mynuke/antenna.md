# MyCoin-Antenne

Ein Block zum Kaufen von Ressourcen mit MyCoin. Er wird mit einem [Computer](../general/computer.md) verbunden und erscheint als Komponente `mycoin_antenna`.

## Eigenschaften

- Verbraucht dauerhaft Strom und zusätzlich bei jeder Bestellung. Ohne Strom funktioniert sie nicht.
- Hat ein **3x3**-Inventar. Alle bestellten Gegenstände landen dort.
- Gegenstände lassen sich über die Oberfläche (Rechtsklick) oder mit einem Trichter von **jeder Seite** entnehmen. Von außen kann nichts eingelegt werden.
- Bezahlt wird vom Konto des **Besitzers**: desjenigen, der die Antenne aufgestellt hat. Hat sie keinen Besitzer, wird der erste Spieler mit Rechtsklick zum Besitzer.

## Methoden

- `kriptoshop_list()` - Liste der Waren, Preise und Nummern.
- `kriptoshop_buy(Nummer, Anzahl)` - einen Artikel kaufen.
- `mybalance([Name])` - MyCoin-Guthaben (ohne Name das des Besitzers).
- `kriptoshop_owner()` - Name des Besitzers.

Vor der Abbuchung werden Guthaben, Inventarplatz und Energie geprüft. Waren und Preise werden in der [Konfiguration](economy.md) festgelegt.
