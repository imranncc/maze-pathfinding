# Report reproducible search work beside verified route metrics

Shorter queues can accompany more moves or a higher travel cost.

Measure both queue policies on the same immutable map. Verify returned prices against the reverse field and report steps, tolls, turns and explorer effort separately. Keep the batch restricted to connected maps.

## How to challenge the choice

Use a narrow corridor where guidance cannot help and a toll detour where the cheapest path adds two moves. Reject disconnected input.

Run `bash check TrialTest`. See [the test](../../test/TrialTest.java) for the fixture and assertion.

[Verification record](../verification/33-Trial.md)
