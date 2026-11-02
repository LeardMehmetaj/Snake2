# Snake 2

Prog1 group project built with Java Swing and Maven.
The skeleton opens a window; the team will implement the game logic.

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

Use English for documentation, comments, UI text, commit messages and pull requests.
Use descriptive English names for new classes, methods and variables.

- Develop on your own branch and submit changes to `main` through a pull request (PR).
- Keep PRs small and build and run the combined project before merging.
- Reviews are optional. Contributors with write access may merge their own working PRs.
- Leard contributes to the gameboard and also administers GitHub; he is not the sole approver.
- Coordinate changes to shared files, especially between Samed and Leard.
- Agree on class names, method signatures and data types across packages before integration.
- Discuss larger shared features briefly before starting.

**Follow [CONTRIBUTING.md](CONTRIBUTING.md) for the complete step-by-step branch and merge guide**, including commands, GitHub buttons, conflicts and a worked example.

## Repository administration

Invite teammates through Settings > Collaborators.
No required reviews or CODEOWNERS approvals are configured.
The PR workflow is a team agreement; direct pushes to `main` are not technically blocked.
