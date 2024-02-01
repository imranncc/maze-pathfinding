# Maze Pathfinding

Would you pay 10 to move twice, or 4 to move four times? Run five strategies on the same map, replay the commands they produce and draw a route of your own.

## Try it

Use a JDK 21 installation with Bash and standard Unix tools. No dependency downloads or project configuration are required. From this directory run the following.

```sh
bash check
bash demo
bash experiment
```

The demo checks the exact [comparison table](examples/toll.tsv) for this two-row map. Start at S facing east. Each entered cell costs one unless a digit gives its price.

```text
S9E
...
```

The steps solver emits `2F`. The cost solver emits `RFL2FLF`, turning south, east and finally north. Both reach E. The second avoids the toll.

```sh
out=$(mktemp -d)
javac --release 21 -d "$out" src/*.java
java -cp "$out" maze.Main compare examples/toll.map
java -cp "$out" maze.Main verify examples/toll.map RFL2FLF
java -cp "$out" maze.Main draw examples/toll.map RFL2FLF
```

Expect `valid moves=4 turns=3 cost=4` and the trail below. Remove the temporary class directory after use.

```text
S9E
+-+
```

## Compare search work

On 12 unit-cost maps A* settled 796 cells and Dijkstra settled 2,371. With variable tolls the guided queue made 20 more insertions in total. [Reproduce the paired experiment](docs/experiments.md) and inspect the [24 rows](examples/results.tsv). The lab also locates the first costly move, marks unavoidable cells and explains where a wall walk loops.

## Choose a method

| Method | Question | Limitation |
| --- | --- | --- |
| wall | Where does keeping the right wall lead? | A repeated pose stops the walk even when a path exists. |
| marks | How far does a passage-marking explorer actually walk? | Includes backtracking. |
| steps | What is the fewest moves to E? | Ignores prices and turns. |
| cost | Which walk pays the least? | Allows extra moves. |
| smooth | Among shortest walks, which uses the fewest quarter-turns? | Turns only break distance ties. |

Grid owns geometry. Search methods emit commands through Walk. Replay checks each command before Compare or Overlay reports a result. Use [the contract](docs/format.md) for input and output details and [the design](docs/design.md) for the search invariants.

Try [the isolated centre](examples/loop.map) to see a stopped wall walk, then [the corner map](examples/bends.map) to compare equal distances. [Validation](docs/validation.md) describes the independent checks. [Troubleshooting](runbooks/local.md) covers failure cases.

This is a bounded, in-memory solver for static rectangular maps. It has no diagonal movement, external map importer or guarantee of compatibility with other command formats.

## Engineering notes

- [Report row widths and invalid map coordinates](docs/decisions/16-Location.md)
- [Check every short command stream and exact run limits](docs/decisions/17-Codec.md)
- [Translate cardinal routes without losing reversals](docs/decisions/18-Compass.md)
- [Locate the first impossible move in expanded command space](docs/decisions/19-Trace.md)
- [Read long routes from bounded ASCII files](docs/decisions/20-Inspect.md)
- [Measure A* and Dijkstra with the same queue policy](docs/decisions/21-Frontier.md)
- [Compute remaining tolls by searching backward from the exit](docs/decisions/22-Field.md)
- [Count shortest walks and mark unavoidable cells](docs/decisions/23-Choices.md)
- [Explain the first move that loses minimum cost](docs/decisions/24-Regret.md)
- [Check all endpoint pairs and walls on three-by-three maps](docs/decisions/25-Pairs.md)
- [Generate connected tree mazes from an explicit seed](docs/decisions/26-Carve.md)
- [Open seeded shortcuts without changing room positions](docs/decisions/27-Braid.md)
- [Vary entry tolls independently of maze topology](docs/decisions/28-Terrain.md)
- [Rotate rectangular mazes and reverse their endpoints](docs/decisions/29-Symmetry.md)
- [Compare replay diagnostics after single-command edits](docs/decisions/30-Perturb.md)
- [Distinguish an isolated start from a repeated wall walk](docs/decisions/31-Cycle.md)
- [Bound frontier work on maximum-area maps](docs/decisions/32-Scale.md)
- [Report reproducible search work beside verified route metrics](docs/decisions/33-Trial.md)
- [Run seeded terrain and route experiments from the terminal](docs/decisions/34-Lab.md)
- [Pin the paired search experiment and its counterexamples](docs/decisions/35-Corpus.md)
