# Contributing

How we work together on Snake 2.

## The basics

- `main` is the shared version of the game. Nobody works on it directly.
- Everyone works on their own branch (see the table in the [README](README.md)).
- Work gets into `main` through a pull request (PR).
- Every branch contains the whole project, but mostly work in your own package.

## Setup (once)

You need Git, JDK 17+ and Maven 3.9+.

```sh
git clone https://github.com/LeardMehmetaj/Snake2.git
cd Snake2
git switch <your-branch>
```

Example: `git switch movement/da-hye`

## Every time you start working

Get the latest changes from your branch and from `main`:

```sh
git switch <your-branch>
git pull
git fetch origin
git merge origin/main
```

## Save and upload your work

Do this once at the end of your work session. First check that the game still builds and runs:

```sh
mvn clean package
mvn javafx:run
```

Then commit and push:

```sh
git add .
git commit -m "short description of what you did"
git push
```

Pushing only updates your branch. It does not change `main`.

## Get your work into main

1. On GitHub, go to **Pull requests → New pull request**.
2. Set **base** to `main` and **compare** to your branch.
3. Check **Files changed**, then click **Create pull request**.
4. Merge it with **Merge pull request → Confirm merge**.

Before merging, make sure the project builds and runs with the latest `main`.
Keep your branch after merging, you can keep using it.

## Conflicts

A conflict happens when two people changed the same lines.

1. Run `git status` to see which files have conflicts.
2. Open them and look for `<<<<<<<`, `=======` and `>>>>>>>`.
3. Keep the right code (talk to the teammate if unsure) and delete the markers.
4. Then:

```sh
git add .
git commit -m "fix merge conflict"
git push
```

if stuck `git merge --abort` cancels the merge and nothing is lost.

## Rules

- Work locally during your session and push everything at once when you're done.
- Never force-push to `main` or someone else's branch.
- Talk to the team before changing code in someone else's package.
- Keep code simple and comments short.
- New shared features get their own branch: `features/<name>-<feature>`.
