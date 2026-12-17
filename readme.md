# Hívd fel anyukádat (Call your mother)

Egyszerű Android-alkalmazás (Android 7.0+, Kotlin), amely naponta emlékeztet, hogy hívd fel anyukádat.

## Funkciók
- Telefonszám mentése és a tárcsázó megnyitása egy gombbal
- Napi emlékeztető a megadott időpontban (ha aznapra még nincs rögzített hívás)
- Napi hívásnapló helyi SQLite-adatbázisban (az utolsó 30 bejegyzés látható,  1 db egyszerű táblában)
- Magyar és angol felület, a rendszer nyelve szerint váltakozva

A tárcsázóból visszatérve az app megkérdezi, hogy sikerült-e beszélnetek; csak az „Igen” válasz kerül rögzítésre hívásként.

## Fájlok
| Fájl | Feladat |
|---|---|
| `MainActivity.kt` | Felület, hívás, előzmények |
| `CallDatabase.kt` | Adatbázis |
| `Settings.kt` | Beállítások |
| `ReminderScheduler.kt` | Ébresztés időzítése |
| `ReminderReceiver.kt` | Értesítés |
| `BootReceiver.kt` | Emlékeztető visszaállítása (pl. újraindítás után) |

## Futtatás
Nyisd meg a `CallYourMother` mappát Android Studióban, várd meg a Gradle-szinkront, majd kattints a **Run** gombra.