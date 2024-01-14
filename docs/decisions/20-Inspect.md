# Read long routes from bounded ASCII files

Shell argument limits can be smaller than a legal walk.

Read at most the byte limit plus one from regular files. Permit a single final line ending. The diagnostic tool prints a trace for invalid walks while syntax errors remain separate.

## How to challenge the choice

Use a 160,001-command route from disk, handle CRLF and fail on extra lines, missing bytes or a file over budget.

Run `bash check InspectTest`. See [the test](../../test/InspectTest.java) for the fixture and assertion.

[Verification record](../verification/20-Inspect.md)
