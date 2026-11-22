# Snake 2

Prog1 group project built with JavaFx and Maven.

## Build and run

Install JDK 17 or newer and Maven 3.9 or newer.

```sh
mvn clean package
java -jar target/snake2-1.0-SNAPSHOT.jar
```

Alternatively, import the Maven project into your IDE and run `snake2.Main`.

## Team and packages

| Package | Responsibility | Contributor(s) | Personal branch |
| --- | --- | --- | --- |
| `snake2.gameboard` | Game Board & Game Loop | Leard | `gameboard/leard` |
| `snake2.movement` | Snake Movement & Controls | Da-Hye | `movement/da-hye` |
| `snake2.food` | Food & Scoring System | Ebtisam | `food/ebtisam` |
| `snake2.collision` | Collision Detection & Game States | Lejna | `collision/lejna` |
| `snake2.features` | Extended Features | Everyone | `features/name-description` |

All packages are under `src/main/java/snake2/`.
Responsibilities are coordination guidelines, not folder access restrictions.
Every branch contains the entire project, not just one person's package.

## Working together

- Code in your Branch then call it in Main.py which will run the game
- Keep pushes and commits small by working the entire session local on your device then push all at once when done
- Reviews are optional. 
- Leard contributes to the gameboard and also administers GitHub
- Coordinate changes to shared files
- Discuss larger shared features briefly before starting.

**Follow [CONTRIBUTING.md](CONTRIBUTING.md) for the complete step-by-step branch and merge guide**, including commands, GitHub buttons, conflicts and a worked example.
