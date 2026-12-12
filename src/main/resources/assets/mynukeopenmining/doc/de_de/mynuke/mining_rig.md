# Mining-Rig

Ein Block, der MyCoin schürft. Er fasst bis zu **8** [Grafikkarten](gpu.md) (Rechtsklick auf den Block öffnet die Oberfläche). Sowohl MyNuke-Karten als auch [OpenComputers-Grafikkarten](gpu.md) werden akzeptiert.

Der Block wird direkt oder über [Kabel](../block/cable.md) mit einem [Computer](../general/computer.md) verbunden und erscheint als Komponente `mining_rig`. Er braucht Strom wie jedes andere OpenComputers-Gerät.

## Funktionsweise

- Ertrag, Stromverbrauch und Lärm werden über alle Karten **addiert**.
- Reicht der Strom nicht, wird in diesem Moment nichts geschürft.
- Geschürfte Münzen gehen auf das Konto des Spielers, dessen Name beim Start angegeben wurde.
- Ein laufendes Rig ist laut. Je lauter die Karten, desto weiter ist es zu hören.
- Wird der Block zerstört, fallen die Karten heraus.

## Methoden

- `mining_start(Name)` - Mining für einen Spieler starten.
- `mining_stop()` - Mining stoppen.
- `mining_status()` - Zustand, Karten, Stromverbrauch, Lärm.
- `mybalance([Name])` - MyCoin-Guthaben.

Details und Beispiele: [API](api.md).
