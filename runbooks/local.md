# Diagnose a local run

1. Check that both `java -version` and `javac -version` select JDK 21. Run `bash check GridTest`. Stop on a compiler failure.
2. Run `bash demo` from the project root. A table difference identifies the first changed method. Replay that row with verify before changing any expected output.
3. For status 2, check widths, ASCII characters and endpoint counts. Count expanded commands from one. Try a prefix ending at the reported collision and compare its heading with the map.
4. For status 3, check the path and permissions. Use a regular local file. Avoid pipes or devices that can block while reading.
5. If wall stops, inspect steps. If steps reports unreachable, inspect the blocked cells before changing the algorithm. If two complete solvers disagree on reachability, preserve a fictional minimal reproduction and stop using that result.

The tools only read maps. The scripts discard their temporary classes on exit. Restore a clean source copy and rerun the smallest failing test before comparing full output. Share only invented maps and concise diagnostics.
