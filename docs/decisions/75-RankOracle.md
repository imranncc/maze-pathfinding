# Check ranked routes for gaps and duplicate walks

Correct total counts do not guarantee that rank selection reaches each route exactly once.

Enumerate the smallest rectangular monotone routes by independent bit combinations. Compare the whole set and reject the first index beyond it.

## Regression check

Match all 35 routes across a five-by-four rectangle. A disconnected map must reject even rank zero.

Run `bash check RankOracleTest`. The [fixture and assertions](../../test/RankOracleTest.java) exercise this choice.

[Verification record](../verification/75-RankOracle.md)
