# Cross-check route policies by enumerating simple walks

Comparing optimized searches that share a graph representation can miss a common error.

Enumerate simple routes directly from character coordinates. Positive tolls and the triangle inequality for quarter-turns make cycles unnecessary. Check deadlines, steering, peak price and one waiver.

## Regression check

On all 128 corner masks with rotating tolls, compare returned scores and reconstructed walks to independent optima.

Run `bash check SmallPolicyTest`. The [fixture and assertions](../../test/SmallPolicyTest.java) exercise this choice.

[Verification record](../verification/64-SmallPolicy.md)
