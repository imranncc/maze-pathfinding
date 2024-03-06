# Maze Pathfinding

A two-step shortcut costs ten. Walking four steps around it costs four. Which route would you choose with three moves left, a price for turning, or a closed crossing?

`maze-pathfinding` is a Java 21 toolkit for comparing breadth-first search, Dijkstra and A* on the same grid. Replay a walk, measure the cost of a detour or find the crossings that keep the exit reachable. The examples use fictional maps and require only the JDK and Bash.

## Try the smallest case

Use JDK 21 and Bash with standard Unix tools. From the project directory run the following.

```sh
out=$(mktemp -d)
javac --release 21 -d "$out" src/*.java
java -cp "$out" maze.Main compare examples/toll.map
java -cp "$out" maze.Bench offers examples/toll.map
java -cp "$out" maze.Bench impact examples/toll.map
```

```text
S9E       2F          2 moves, 0 turns, cost 10
...       RFL2FLF     4 moves, 3 turns, cost 4
```

Start facing east. The first walk crosses the 9 and enters the exit for one more unit. The second goes south, east twice and north. Close any cell on the lower row and the cheapest remaining route costs six more. Use `maze.Main verify examples/toll.map 2F` to check the shortcut independently. Remove the temporary class directory when finished.

## Reproduce the checks

```sh
bash check
bash demo
bash experiment
bash review
```

The first command compiles with lint warnings fatal and runs the test programs. The next three check the [small example](examples/toll.tsv), [paired terrain study](examples/results.tsv) and [30-site comparison](examples/study.tsv). The last command also prints fresh timing samples. Sample values can vary. Run `bash check GraphOracleTest` for the independent distance-matrix comparison.

## What changes the answer?

| Question | Starting point |
| --- | --- |
| Will my walk reach the exit? | [Map and command format](docs/format.md) and [batch replay](examples/walks.txt) |
| Is guidance worth the queue space? | [24 paired trials](docs/experiments.md) |
| Can a mandatory shortest-path cell have a bypass? | [Outage analysis and route policies](docs/field-guide.md) |
| Does compression always help? | [Work counts and timing protocol](docs/field-guide.md#search-work) |
| What should I do if the output changes? | [Local runbook](runbooks/local.md) and [test design](docs/validation.md) |

Grid owns geometry. Search methods return relative commands, which Replay checks and prices. The independent Trace interpreter locates the first blocked step. Planner maintains additional state when the objective depends on heading, time or a checkpoint. Network examines connectivity. Study runs fixed experiments through the same APIs.

Read the [design overview](docs/design.md) or [decisions and verification records](docs/evidence.md). The tools assume trusted local files, four-way movement, positive entry tolls and at most 65,536 cells. Some analyses have smaller explicit limits. A suggested wall opening is a change to a fictional grid. No physical accessibility or safety claim follows from it.
