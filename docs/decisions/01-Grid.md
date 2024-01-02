# Parse bounded terrain maps with explicit endpoints

Preserve rows and reject ambiguous entrances before searching.

Use a flat row-major grid with explicit endpoints. A rectangular layout makes indexing cheap but requires a column check before moving east or west. Treat a final line ending separately from a blank row.

## Regression check

Accept CRLF, reject ragged rows, duplicates, missing endpoints, zero and oversized maps.

Run `bash check GridTest`. Inspect [the check](../../test/GridTest.java) for the exact inputs and expected results.

[Verification record](../verification/01-Grid.md)
