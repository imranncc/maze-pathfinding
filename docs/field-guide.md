# Field guide

Compile with the README instructions. In the same Bash session define the following helper.

```sh
bench() { java -cp "$out" maze.Bench "$@"; }
bench import examples/gates.txt
bench direction examples/gates.map 2FRFL2F
bench locate examples/toll.map '4L  9F'
bench batch examples/toll.map examples/walks.txt
```

## Input and diagnosis

The default format uses S and E. The optional drawing format uses # and literal spaces. Its top and bottom are solid. Exactly one space on the left and one on the right identify entrances. Preserve trailing spaces. The opening at the end of row three in [the drawing](../examples/gates.txt) is significant. The importer requires at least three rows and columns. Export rejects tolls or other cells the drawing cannot preserve.

| Bench arguments | Output |
| --- | --- |
| import DRAWING or export MAP | Converted text on standard output |
| direction MAP ROUTE | east, west, both or neither. Start at S facing east or E facing west. |
| return MAP ROUTE | A west-facing return along the same edges. Revisiting S on the outbound walk can invalidate the return. |
| locate MAP ROUTE | One-based source token, occurrence and expanded instruction. Source zero means there is no offending token. Cell IDs are zero-based row-major. |
| batch MAP FILE | Up to 256 lines, one walk per line. Internal blanks produce syntax rows. Expanded total at most 786,432 instructions. |
| coach MAP ROUTE | Report excess quarter-turns, repeated edges, excess price and a loop-erased route. Offer a cheapest suffix for a legal unfinished prefix. |

Input files for Bench are limited to 196,608 bytes. Use regular local files. Quote spaced routes as one shell argument. Byte limits do not protect against a slow input source. Output goes to the console. Status 2 indicates malformed input and 3 indicates a file error. Ordinary analytical outcomes such as neither, blocked and infeasible return zero. Batch syntax errors belong to their individual rows.

## Outage analysis and route policies

```sh
bench impact examples/toll.map
bench steer examples/toll.map 3
bench deadline examples/toll.map 3
bench via examples/toll.map 2,2
bench map one_gate > "$out/court.map"
bench impact "$out/court.map"
```

| Bench arguments | Interpretation |
| --- | --- |
| offers MAP | Nondominated move and toll pairs on at most 128 cells |
| deadline MAP N | Least price within N moves, subject to two million layer entries |
| steer MAP P | Entry price plus P per quarter-turn. P is a nonnegative integer. |
| peak MAP | Minimize the largest entry price then moves |
| coupon MAP | Optionally waive one numbered entry. The score reflects the waiver. |
| via MAP ROW,COLUMN | Fewest steps through a one-based checkpoint before first exit |
| clearance MAP R | Require a diamond of radius R free of walls and outside cells |
| rank MAP K | Zero-based shortest walk ordered east, south, west, north. Counts saturate at the maximum signed long. |
| impact MAP | Number of separating cells and one-based closures that increase cost or disconnect. For a disconnected grid, propose a minimum number of wall openings. |

Scores depend on the chosen policy. Price always counts each entered cell before concessions. A deadline above the number of cells minus one is reduced to that simple-path bound. The layered search rejects a larger allocation even if a cheaper implementation could find a solution. The closure sweep stops at two million cells times route moves. A cell outside one cheapest route cannot raise the optimum when removed. A cell on every shortest walk can still have a longer bypass.

## Search work

```sh
bench study
bench ties
bench map loops_19 > "$out/loops.map"
bench row loops_19
bench time loops_19 15 > "$out/timing.tsv"
bench summary "$out/timing.tsv"
```

The [full table](../examples/study.tsv) uses eight seeds (3, 7, 11, 19, 23, 31, 41, 53). Each seed generates a depth-first tree, a shuffled-wall spanning tree and a 35 percent shortcut variant with terrain seed increased by 1,000. Each layout has 24 by 16 rooms. Six controls add two warehouses, two courtyards, a switchback and an open square.

Floor and edges count open vertices and undirected passages. Cycles is the number of independent cycles. Cuts counts non-endpoint cells essential for reachability. Steps is minimum movement, price is minimum toll and marked counts actual moves during passage exploration. Plain, deep and index count settlements for heap Dijkstra and two A* tie policies. Deep prefers larger paid cost before cell index. Index uses cell index alone. Arcs counts directed compressed corridors. Junctions counts settled vertices after compression. Building that graph also scans the input.

| Case | Plain | Deep | Index | Arcs | Junctions |
| --- | ---: | ---: | ---: | ---: | ---: |
| Switchback | 1,121 | 1,121 | 1,121 | 2 | 2 |
| Open square | 1,024 | 63 | 1,024 | 3,964 | 1,022 |
| One gate | 906 | 497 | 737 | 4,014 | 899 |
| Two gates | 1,058 | 497 | 737 | 4,016 | 1,048 |

Deeper-first reduced settlements in 25 cases and tied in five. A separate [counterexample](../examples/trap.map) requires ten versus eight. Run `bash check CrossoverTest` to reproduce it. The additional case was selected to challenge the aggregate result and is outside the 30 rows.

Timing uses one JVM invocation per map, three warm-up rounds and 1–30 recorded rounds. The order of heap, buckets and junctions rotates. Use a multiple of three to balance slots. Route construction includes compression and excludes parsing, validation and printing. Each walk must replay at the optimum. Summary accepts LF or CRLF with one optional final line ending. Blank data rows are invalid. Each round needs three ordered slots with the same price and integer nanoseconds. It retains all samples and reports nearest-rank median, 90th percentile and maximum. Compilation, memory reclamation and competing processes can change timings. Compare distributions on the same machine. Never promote one fastest run to a general guarantee.

If an output changes, reproduce the map by ID, check the price first, then inspect tie order, graph construction and counts. Keep the original fixture until the discrepancy has a verified cause.
