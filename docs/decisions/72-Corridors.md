# Collapse straight and winding corridors into weighted edges

Long degree-two corridors increase frontier work even when they offer no choice.

Retain endpoints and every non-degree-two junction. Follow each outgoing corridor to the next retained cell, including bends. Charge the destination in each direction, which makes reverse prices asymmetric.

## Regression check

Compress a bent path to two nodes and two directed edges. Keep parallel alternatives on a ring and check direction-dependent tolls.

Run `bash check CorridorsTest`. The [fixture and assertions](../../test/CorridorsTest.java) exercise this choice.

[Verification record](../verification/72-Corridors.md)
