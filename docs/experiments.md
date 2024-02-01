# Which search uses less work?

Run `bash experiment` to regenerate [the table](../examples/results.tsv) and [the small seed map](../examples/seed.map) in a disposable directory. The script compares both files before displaying the example analyses. The sample uses five by three rooms and is separate from the 24 trials.

## Method

Four seeds (7, 19, 41, 83) each produce a 12 by 8 room tree. Open internal separators at thresholds of 0, 35 and 100 percent. Assign either unit prices or digits 1 through 9. Within each pair only terrain changes. At 100 percent every connector is open, so some unit maps coincide. These are controlled cases, not independent samples of real mazes.

Carve uses a depth-first stack with candidates ordered east, south, west, north. Braid samples separators in row order using the seed XOR 0x73fade. Terrain uses the seed plus 1000 and visits eligible cells in row order. Java Random uses a 48-bit internal state. Distinct input seeds can collide.

The d columns use accumulated price. The a columns add Manhattan distance. Both queues break score ties toward higher paid cost, then lower cell index. A settlement counts a current entry removed from the queue including the goal. Pushes include the start and improvements. Peak counts simultaneous entries including stale entries. Compare uses the plain five methods. The experiment adds the guided search and checks every reported optimum against a reverse cost field.

| Price range | Dijkstra settled | A* settled | Dijkstra pushes | A* pushes |
| --- | ---: | ---: | ---: | ---: |
| 1 | 2,371 | 796 | 2,378 | 944 |
| 1–9 | 2,339 | 2,277 | 2,358 | 2,378 |

The guided queue had a larger peak in 18 of 24 rows. Seed 41 on the weighted tree settled 115 cells either way. Seed 19 with 35 percent shortcuts kept the distance at 40 and cut turns from 14 to 6. Its weighted shortest walk cost 216. Optimizing price reduced that to 185. These are deterministic work counts. No elapsed-time or heap-byte advantage follows from them.

## Repeat one case

With the classes compiled as in the README, run the following in Bash.

```sh
java -cp "$out" maze.Lab generate 12 8 19 35 9 > "$out/terrain.map"
java -cp "$out" maze.Lab trial "$out/terrain.map"
java -cp "$out" maze.Lab choices "$out/terrain.map"
java -cp "$out" maze.Lab explain examples/toll.map 2F
java -cp "$out" maze.Lab wall examples/loop.map
java -cp "$out" maze.Lab relative SEEN
java -cp "$out" maze.Inspect examples/toll.map examples/detour.txt
```

Generate takes columns, rows, seed, opening percentage and maximum toll. Dimensions count rooms. The actual rectangle includes separators and a border, giving (2 columns + 1) × (2 rows + 1) cells. Supply at least two rooms within the cell cap. Trial requires a reachable exit. The case column encodes seed, opening percentage and maximum price in the corpus. A single trial uses input as its label. The step columns describe the first breadth-first walk. Cheap moves and optimum describe Dijkstra. Marks moves include exploration and wall gives the local stop reason.

Choices reports minimum moves and the number of shortest walks, capped at 9,223,372,036,854,775,807. A count at that limit is a lower bound. A forced intermediate cell is ! and an optional shortest cell is ?. Other cells retain their terrain. Disconnected endpoints yield -1 moves and zero paths. Explain reports excess cost and the first losing forward move, or zero on an optimal walk. Wall reports the number of moves before a cycle and its period. Relative accepts NESW letters and assumes east at the start.

Inspect accepts a regular ASCII route file with one optional final LF or CRLF. Trace positions and command indices start at one. A blocked move reports the last safe cell. An unfinished walk reports the number of instructions consumed. Status 1 means a syntactically valid walk failed. Syntax and file errors return 2 and 3. Lab uses 2 for input errors and 3 for read errors. Keep all inputs local and trusted.

If a diff appears, rerun the particular seed, inspect the first changed metric and compare it with the price field. Preserve both outputs until the policy change or defect is understood.
