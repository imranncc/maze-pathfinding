# Maze Pathfinding

Would you pay 10 to move twice, or 4 to move four times? Run five strategies on the same map, replay the commands they produce and draw a route of your own.

## Try it

Use a JDK 21 installation with Bash and standard Unix tools. No dependency downloads or project configuration are required. From this directory run the following.

```sh
bash check
bash demo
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
