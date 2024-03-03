# Show route alternatives under movement and steering limits

A lower composite score can conceal a higher toll.

Present raw moves, turns and entry prices next to each compact route. Show the policy score separately. Replay every result before displaying it.

## Regression check

On a toll grid compare all three offers, the deadline choice and the steering penalty. Report infeasibility instead of a blank route.

Run `bash check OffersTest`. The [fixture and assertions](../../test/OffersTest.java) exercise this choice.

[Verification record](../verification/93-Offers.md)
