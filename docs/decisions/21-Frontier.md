# Measure A* and Dijkstra with the same queue policy

Runtime alone cannot show whether a heuristic reduces exploration.

Toggle Manhattan distance on one priority queue. Each legal step costs at least one, so the estimate is consistent. Break ties toward greater paid distance then lower cell index. Count settled cells, pushes and peak queue entries separately. A different tie rule changes work even at the same price.

## How to challenge the choice

On an open 3×3 square expect five settled cells with guidance and nine without. Verify equal expense on the toll detour and exhaustion on a blocked row.

Run `bash check FrontierTest`. See [the test](../../test/FrontierTest.java) for the fixture and assertion.

[Verification record](../verification/21-Frontier.md)
