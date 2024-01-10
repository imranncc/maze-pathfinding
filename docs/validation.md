# Validation guide

Run `bash check` to compile all source and tests with lint warnings treated as errors. A focused run such as `bash check OracleTest` runs one program. Tests throw errors directly and work without JVM assertion flags.

| Check | Distinguishing observation |
| --- | --- |
| ReplayTest | Both arms of a square succeed with costs 10 and 2. A trailing turn fails. |
| MarksTest | A two-cell blind alley produces five moves before the adjacent exit. |
| SmoothTest | The first shortest walk turns three times. Another six-move walk turns twice. |
| OracleTest | Iterate all 128 wall masks between opposite corners of a 3×3 map with fixed tolls. Compare distance, price and turn ties with exhaustive simple walks. |
| LimitTest | A 65,536-cell line produces 65,535 moves costing 589,807 for every method. |

The oracle uses independent x and y bounds, a fixed turn table and direct digit conversion. Removing a cycle strictly improves distance and price, so simple walks suffice for these objectives. Exploration routes need only replay successfully when returned. Wall following may stop. The reference search does not enumerate all sizes, toll combinations or endpoint placements. Replay shares Grid with production search, so explicit row-boundary checks remain necessary.

To challenge the comparison in a disposable copy, charge one for every step inside Cheapest. CheapestTest should fail on the expensive shortcut. If it stays green, inspect the route and the fixture before trusting the comparison.
