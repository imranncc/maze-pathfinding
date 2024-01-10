# Expose bounded map input, route checks and comparisons

Reviewers need reproducible output and errors without writing route files.

Keep parsing, verification and drawing available as read-only terminal operations. Bound input before decoding, send diagnostics to standard error and use distinct exit codes for invalid input and file failures.

Check the file type before opening the stream. A byte limit alone cannot stop a read from waiting on a named pipe. This assumes trusted local inputs and a stable file during the check.

## Regression check

Read a regular map file. Reject a directory before opening it, report missing files and distinguish malformed commands from excessive input.

Run `bash check MainTest`. Inspect [the check](../../test/MainTest.java) for the exact inputs and expected results.

[Verification record](../verification/13-Main.md)
