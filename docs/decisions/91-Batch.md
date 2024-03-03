# Audit multiple walks without stopping at a malformed record

A single invalid command can hide results for all later lines in a field log.

Read a bounded file of one route per line. Preserve blank lines as syntax failures and report one row per input. Bound total expansion across records to prevent many tiny compressed runs from amplifying work.

## Regression check

Keep valid walks after malformed and blocked lines. Reject a batch exceeding the shared command budget.

Run `bash check BatchTest`. The [fixture and assertions](../../test/BatchTest.java) exercise this choice.

[Verification record](../verification/91-Batch.md)
