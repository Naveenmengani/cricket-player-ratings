# Cricket player ratings

[![Build and tests](https://github.com/Naveenmengani/cricket-player-ratings/actions/workflows/checks.yml/badge.svg?branch=main)](https://github.com/Naveenmengani/cricket-player-ratings/actions/workflows/checks.yml)

Parse match records and compare how two player roles calculate a rating.
The console reads a player ID, name, match count, one score per match, playing zone, role and two performance counts.

[Record parser](src/com/sbbc/utility/SBBCUtility.java) · [Scoring rules](src/com/sbbc/model) · [Test cases](test/Checks.java)

## Try a player

With JDK 21, run these commands from the project root.

```sh
mkdir -p out
javac -d out src/com/sbbc/*/*.java test/Checks.java
java -ea -cp out Checks
java -cp out com.sbbc.main.UserInterface
```

Choose **2** and paste one of the sample records.

```text
HYDE1234A:Sam R:2:100:51:South:Batsman:1:1
HYDE1234B:Lee:1:4:East:Bowler:2:1
```

### Output for the first record

```text
HYDE1234A | Sam R | South | 2 matches | 151 runs
Hundreds = 1 | Fifties = 1 | Rating = 0.30
```

Sam scored **151 runs** across two matches, with one hundred and one fifty. The first record yields a **0.30** rating.

| Role | Last two fields | Points |
| --- | --- | --- |
| Batsman | Hundreds, fifties | 10 per hundred and 5 per fifty |
| Bowler | Maidens, hat-tricks | 5 per maiden and 10 per hat-trick |

The exercise rating equals points multiplied by matches and divided by 100.
IDs must contain four capital letters, four digits and one final capital letter.
Each score of 50–99 counts as one fifty. A score of 100 or more counts as one hundred, even if the player scored 200. The parser checks both batting counts against the individual scores before calculating the rating.

Malformed records return to the menu. Choose **3** to exit.

## Verified builds

GitHub Actions compiles the application and runs the [checks](test/Checks.java). Run the extracted JAR with `java -jar cricket.jar` on Java 21. Open the [latest successful main run](https://github.com/Naveenmengani/cricket-player-ratings/actions/workflows/checks.yml?query=branch%3Amain+is%3Asuccess) while signed in to GitHub. Build downloads expire after seven days.
