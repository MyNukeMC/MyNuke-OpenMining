# MyCoin-Wirtschaft

**MyCoin** wird in der Welt für jeden Spieler getrennt gespeichert und ist an dessen Konto gebunden. Das Guthaben zeigt die Methode `mybalance` oder der Befehl `/mycoin`.

## Verdienen

Stelle ein [Mining-Rig](mining_rig.md) auf, setze [Grafikkarten](gpu.md) ein, schließe Strom und einen [Computer](../general/computer.md) an und führe `mining_start("Name")` aus.

## Ausgeben

Die [Antenne](antenna.md) verkauft Waren aus der Shop-Liste. Liste und Preise legt der Administrator in `config/mynukeopenmining.cfg` im Abschnitt `shop` fest. Die Artikelnummer entspricht der Zeilennummer.

Zeilenformat: `Gegenstand[@Meta]=Preis pro Stück[|Name]`. Beispiel: `minecraft:diamond=40`.

## Chat-Befehle

- `/mycoin` oder `/mycoin balance [Spieler]` - Guthaben anzeigen.
- `/mycoin item` - zeigt den internen OpenComputers-Namen des Gegenstands in der Hand und wie er im Rig wirkt.
- `/mycoin give|take|set <Spieler> <Betrag>` - nur für Operatoren.
