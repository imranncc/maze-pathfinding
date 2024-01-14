# Compute remaining tolls by searching backward from the exit

Reversing an entry-weighted graph can charge the wrong end of an edge.

A reverse relaxation adds the price of entering the current cell. One field answers repeated queries for any open starting cell. Building the entire field costs more than stopping at the first answer.

## How to challenge the choice

A traveller already on a nine pays one to enter the adjacent exit. A traveller at the entrance can detour for four. Return -1 for isolated cells.

Run `bash check FieldTest`. See [the test](../../test/FieldTest.java) for the fixture and assertion.

[Verification record](../verification/22-Field.md)
