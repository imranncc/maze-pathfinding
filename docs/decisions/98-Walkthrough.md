# Reproduce the gate, outage and queue experiments end to end

Library tests cannot detect a broken console contract, missing fixture or a stale experiment table.

Keep recorded deterministic rows in the repository. Diff the complete experiment and inspect a separate adverse case. Keep machine-dependent timing samples outside the expected output.

## Regression check

Reproduce 30 work rows and the withheld tie case. Run the console walkthrough for invalid syntax, missing input, alternate gates and price-sensitive closures.

Run `bash check WalkthroughTest`. The [fixture and assertions](../../test/WalkthroughTest.java) exercise this choice.

[Verification record](../verification/98-Walkthrough.md)
