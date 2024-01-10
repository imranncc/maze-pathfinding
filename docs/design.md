# Search invariants

Grid stores one row-major string and checks horizontal boundaries before stepping. Walk converts absolute headings to relative commands. A reversal emits two right turns. Replay interprets those commands from the entrance and charges only forward moves. This separation lets a reviewer submit a route that no solver selected.

## Decision 1 · Keep local exploration observable

A right-hand explorer tries right, straight, left and back. On a deterministic map a repeated cell and heading repeats the entire future. Tracking only the cell could stop a legitimate return from a dead end. Tracking four poses per cell bounds the search. Revisit this rule if the map changes during a walk.

The Trémaux-style explorer records each edge in both directions. It crosses a new passage once, immediately returns from a known junction and otherwise stacks the reverse direction until the child is exhausted. Each undirected edge is crossed at most twice. Recording every crossing costs more space than keeping a solution stack and preserves the effort spent exploring. On a grid with V cells there are fewer than 2V edges. At most three instructions per crossing fit the 12V decoder allowance.

## Decision 2 · Separate distance from price

Breadth-first search enqueues a cell once. FIFO order makes the first predecessor a shortest one. Positive entry tolls call for Dijkstra when optimizing expense. The priority queue orders by accumulated cost then cell index. Only strict improvements replace a predecessor. Both scan east, south, west, north and recover a walk by reversing inbound directions. Unit cost alone would make the extra heap unnecessary. Negative tolls would invalidate the settled-distance argument.

## Decision 3 · Keep headings until a distance layer closes

A shortest walk has shortest prefixes. Smooth discards longer prefixes but retains each incoming heading at minimum distance. Before any next-layer state is removed, every current-layer parent has had a chance to lower its turn count. Compare the four exit headings before reconstruction. A single predecessor saves memory but can force an extra turn. A weighted sum would require a new policy for exchanging moves for turns.

The grid has bounded degree. All methods use O(V) storage. Dijkstra takes O(V log V) time. The others take O(V). These are growth bounds, independent of runtime measurements.
