# Run seeded terrain and route experiments from the terminal

Reproducing a comparison requires dimensions, seed, shortcut density and prices.

Expose a separate experiment command so existing comparison output stays fixed. Use a paired corpus with fixed topology and price seeds. Print map bytes on standard output for independent replay.

## How to challenge the choice

Generate a two-room map, check correct shortcut analysis, compare duplicate corpus results and reject incomplete options.

Run `bash check LabTest`. See [the test](../../test/LabTest.java) for the fixture and assertion.

[Verification record](../verification/34-Lab.md)
