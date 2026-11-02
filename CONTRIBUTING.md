# Team workflow: from your branch to main

## 1. Understand the two directions

`main` (without a dot) is the team's shared version.

- **main -> your branch:** bring in your teammates' latest changes before testing.
- **your branch -> main:** publish your completed work through a pull request.

Git merges changes to files; it does not automatically connect Java components.
A movement class and a gameboard class can merge without conflicts yet still need
compatible methods and calls in the game loop. Agree on these interfaces together.
Leard and Samed coordinate gameboard integration, but everyone is responsible for
making their component work with the shared project.

## 2. Get the project and select your branch

Accept the repository invitation first. Install Git, JDK 17+ and Maven 3.9+.
Clone once:

```sh
git clone https://github.com/LeardMehmetaj/Snake2.git
cd Snake2
git fetch origin
git switch --track origin/movement/da-hye
```

The example uses Da-Hye's branch. Substitute your own branch from the README.
The tracking command is only needed when that branch does not exist locally.
On later visits use `git switch movement/da-hye`.

All commands below run inside the cloned repository.

## 3. Start each work session with the latest shared changes

Finish and commit your current changes before switching branches or merging.
Run `git status` and make sure the working tree is clean.

On your personal branch:

```sh
git switch movement/da-hye
git pull --ff-only
git fetch origin
git merge --no-edit origin/main
```

The pull updates your branch from its GitHub copy. The merge adds changes from
the shared main branch. It does not publish your work to main.
If pull reports divergent history, stop and inspect it with the team; do not force-push.

## 4. Implement, test, commit and push

Work primarily in your assigned package. Every branch still includes all packages.
Before committing, inspect your changes:

```sh
mvn clean package
java -jar target/snake2-1.0-SNAPSHOT.jar
git status
git diff
```

Try the feature in the running application, then close it.
Stage only intended files (include other files individually if you changed them):

```sh
git add src/main/java/snake2/movement/
git commit -m "Add keyboard movement controls"
git push
```

A push updates your branch on GitHub. **It does not change main.**
Do not wait until your whole component is finished: merge small working steps.

## 5. Open a pull request on GitHub

1. Open the repository, then **Pull requests -> New pull request**.
2. Set **base: main** (destination).
3. Set **compare: movement/da-hye** (your source branch).
4. Inspect **Files changed**. The PR contains all changes on that branch, not just
   changes in its namesake folder.
5. Click **Create pull request**, use an English title and complete the template.
6. Use a draft PR if the work is not ready. Mark it ready when it works.

An optional teammate review is useful for shared interfaces, but it is not required.
If there are no differences, there is nothing new to merge.

## 6. Update and test before merging

If another PR has entered main since your last update, bring main into your branch:

```sh
git fetch origin
git merge --no-edit origin/main
mvn clean package
java -jar target/snake2-1.0-SNAPSHOT.jar
git push
```

Run the application and check how your work behaves with the other components.
The existing PR updates automatically when you push to its source branch.
Merge PRs one at a time, refreshing main and retesting when another merge lands.
There is no mandatory person-by-person order; merge dependencies first.

## 7. Merge your PR into main

On the ready PR:

1. Check that it targets `main`, shows the intended files and has no conflicts.
2. Confirm that the combined project builds and works. There is currently no
   automated build workflow; do these checks locally.
3. Use **Merge pull request** (the **Create a merge commit** option).
4. Click **Confirm merge**.

For these reusable personal branches, use a regular merge commit consistently.
Keep your personal branch after merging so you can continue using it.
A contributor with write access can merge their own PR; Leard does not have to approve it.

Now the changes are in GitHub's main branch. Other people's local files and personal
branches do not update automatically.

## 8. Everyone gets the merged work

To update your local main:

```sh
git switch main
git pull --ff-only
```

To continue on your personal branch with the combined code:

```sh
git switch movement/da-hye
git fetch origin
git merge --no-edit origin/main
git push
```

Again, substitute your own branch. Commit unfinished work before switching.

## 9. Example with this team

1. Da-Hye pushes movement controls to `movement/da-hye`, opens a PR to main,
   tests it and merges it.
2. Ebtisam merges `origin/main` into `food/ebtisam`. Her branch now has
   both her food work and the merged movement controls.
3. Ebtisam checks the combined behavior, pushes, opens her PR and merges it.
   Git applies her changes without replacing main with an old full copy.
4. Lejna brings main into `collision/lejna`, integrates and tests collision
   behavior, then merges her PR.
5. Samed and Leard follow the same steps on their separate gameboard branches.
   They coordinate changes to the same gameboard files and connect component
   calls through agreed interfaces.

This is an example, not a required merge order. If a change depends on a method
that does not exist in main yet, merge that prerequisite first or coordinate a
small shared interface change before proceeding.

## 10. Resolve conflicts without losing work

A conflict means Git cannot automatically combine particular changes, often
because two people edited the same lines. It is not a reason to overwrite a branch.

1. Commit your own work, then run `git fetch origin` and
   `git merge --no-edit origin/main` on your personal branch.
2. Run `git status` to see the conflicted files.
3. Open them in your IDE. Resolve the sections marked with
   `<<<<<<<`, `=======` and `>>>>>>>`.
4. Combine the intended behavior with the teammate who changed those lines.
   Do not blindly accept all of one side. Remove all conflict markers.
5. Stage each resolved file with `git add path/to/file`.
6. Run `git commit -m "Merge main and resolve conflicts"`.
7. Build and run the project, fix any integration errors, commit fixes and push.
8. Return to the PR; it will show the updated result.

If unsure during the merge, `git merge --abort` cancels that in-progress merge.
Start merges with a clean working tree. Do not use force-push or delete teammates'
changes to make a conflict disappear.

## 11. Extended features

Create a dedicated branch from up-to-date main for each shared feature:

```sh
git switch main
git pull --ff-only
git switch -c features/leard-pause-menu
# Implement and commit your change.
git push -u origin features/leard-pause-menu
```

Use the same PR and testing steps. Each feature should have a clear contributor
or agreed collaboration plan, even though everyone may work in the features package.

## GitHub references

- [Merging a pull request](https://docs.github.com/en/pull-requests/how-tos/merge-and-close-pull-requests/merging-a-pull-request)
- [Keeping a pull request up to date](https://docs.github.com/en/pull-requests/how-tos/create-pull-requests/keeping-your-pull-request-in-sync-with-the-base-branch)
- [Merge conflicts](https://docs.github.com/en/pull-requests/reference/merge-conflicts)
