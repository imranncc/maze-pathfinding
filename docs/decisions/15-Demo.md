# Reproduce the toll, loop and turn trade-offs from the terminal

Comparisons should fail visibly if a route or exit status changes.

Keep tiny hand-checkable maps and a fixed expected table. Compare output and exit codes in a temporary directory. A deliberate tie-policy change therefore requires a reviewer to inspect the changed route.

## Regression check

Diff the toll table and overlay, check the loop and turn examples and exercise exit codes 2 and 3.

Run `bash demo`. Inspect [the check](../../demo) for the exact inputs and expected results.

[Verification record](../verification/15-Demo.md)
