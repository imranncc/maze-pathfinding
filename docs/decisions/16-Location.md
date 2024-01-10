# Report row widths and invalid map coordinates

A generic row error leaves trailing spaces and mixed-width maps hard to distinguish.

Scan characters directly. One-based positions are easier to check in a text editor. Retain strict ASCII so column numbers do not depend on tab stops or Unicode display width.

## How to challenge the choice

Reject a space in column two, a short line and a bare carriage return at their first offending coordinates. Preserve CRLF support.

Run `bash check LocationTest`. See [the test](../../test/LocationTest.java) for the fixture and assertion.

[Verification record](../verification/16-Location.md)
