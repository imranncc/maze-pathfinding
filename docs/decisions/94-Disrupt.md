# Explain disconnections and price-sensitive closures

A bottleneck report should distinguish an existing failure from a hypothetical closure.

Render a proposed wall-opening map only for disconnected inputs. Otherwise show one-based locations and the added price or loss of access. Limit large sweeps to a structural count.

## Regression check

Check two repair openings, one corridor outage, a bypass price and a map without sensitive cells.

Run `bash check DisruptTest`. The [fixture and assertions](../../test/DisruptTest.java) exercise this choice.

[Verification record](../verification/94-Disrupt.md)
