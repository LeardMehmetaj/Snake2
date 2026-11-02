# Snake 2

Prog1 group project built with Java Swing and Maven.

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
| `snake2.gameboard` | Game Board & Game Loop | Samed | `gameboard/samed` |
| `snake2.movement` | Snake Movement & Controls | Da-Hye | `movement/da-hye` |
| `snake2.food` | Food & Scoring System | Ebtisam | `food/ebtisam` |
| `snake2.collision` | Collision Detection & Game States | Lejna | `collision/lejna` |
| `snake2.features` | Extended Features | Everyone | `features/name-description` |

All packages are under `src/main/java/snake2/`.
Responsibilities are coordination guidelines, not folder access restrictions.
Every branch contains the entire project, not just one person's package.

## Working together

- Develop on your own branch and submit changes to `main` through a pull request (PR).
- Keep PRs small and build and run the combined project before merging.
- Reviews are optional. Contributors with write access may merge their own working PRs.
- Leard contributes to the gameboard and also administers GitHub
- Coordinate changes to shared files
- Discuss larger shared features briefly before starting.

**Follow [CONTRIBUTING.md](CONTRIBUTING.md) for the complete step-by-step branch and merge guide**, including commands, GitHub buttons, conflicts and a worked example.
