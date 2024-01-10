# Minimize terrain cost with a distance-ordered frontier

A FIFO queue silently favors expensive shortcuts.

Use a minimum-price queue and replace a predecessor only on strict improvement. The extra queue work buys a minimum toll even when the route needs additional steps. Positive entry costs justify settling the first current exit label.

## Regression check

Spend four instead of ten on the detour, then choose the shortcut when its toll drops.

Run `bash check CheapestTest`. Inspect [the check](../../test/CheapestTest.java) for the exact inputs and expected results.

[Verification record](../verification/08-Cheapest.md)
