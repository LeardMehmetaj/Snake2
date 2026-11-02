# Snake 2

Snake Gruppenarbeit Prog1.

Gemeinsames Java-Swing-Projekt mit Maven. Das Grundgeruest oeffnet ein Fenster;
die Spiellogik wird vom Team entwickelt.

## Starten

Voraussetzungen: JDK 17 oder neuer und Maven 3.9 oder neuer.

```sh
mvn clean package
java -jar target/snake2-1.0-SNAPSHOT.jar
```

Alternativ das Maven-Projekt in der IDE importieren und `snake2.Main` starten.

## Aufgabenbereiche

| Package | Bereich | Team |
| --- | --- | --- |
| `snake2.gameboard` | Game Board & Game Loop | Samed / Leard |
| `snake2.movement` | Snake Movement & Controls | Da-Hye |
| `snake2.food` | Food & Scoring System | Ebtisam |
| `snake2.collision` | Collision Detection & Game States | Lejna |
| `snake2.features` | Extended Features | Alle |

Alle Packages liegen unter `src/main/java/snake2/`.
Die Zuordnung beschreibt Verantwortlichkeiten, keine Schreibsperren.

## Zusammenarbeit

- `main` enthaelt die gemeinsame funktionierende Version.
- Jede Person arbeitet auf einem eigenen Branch, zum Beispiel
  `gameboard/leard`, `gameboard/samed`, `movement/da-hye`,
  `food/ebtisam` oder `collision/lejna`.
- Fuer weitere Aufgaben neue Branches von aktuellem `main` erstellen:
  `features/name-kurze-beschreibung`.
- Aenderungen ueber einen Pull Request nach `main` zusammenfuehren.
- Vor dem Merge bauen und die betroffene Funktion ausprobieren.
- Keine verpflichtenden Reviews; jeder darf eigene funktionierende PRs mergen.
- Bei Aenderungen an fremden Bereichen freiwillig Ruecksprache halten.
- Groessere gemeinsame Features vorher kurz im Team absprechen.
- Leard arbeitet regulaer am Gameboard mit und verwaltet zusaetzlich GitHub.
  Er ist nicht der alleinige Code-Freigeber.

Beispiel fuer eine neue Aufgabe:

```sh
git switch main
git pull
git switch -c features/mein-name-meine-aufgabe
git add .
git commit -m "Beschreibe die Aenderung"
git push -u origin features/mein-name-meine-aufgabe
```

Danach auf GitHub einen Pull Request nach `main` oeffnen.

## Repository-Verwaltung

Teammitglieder unter Settings > Collaborators einladen.
Keine erforderlichen Reviews oder CODEOWNERS-Freigaben einrichten.
Der PR-Ablauf ist eine Teamvereinbarung; dieses Grundgeruest erzwingt
keine Branch-Schutzregeln.
