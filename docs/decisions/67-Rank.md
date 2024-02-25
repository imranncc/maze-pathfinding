# Select a shortest route by rank without listing every route

The first shortest path can obscure different equally short choices.

Flood from the exit and accumulate the number of descending suffixes. Subtract whole direction groups in east, south, west, north order. Saturate at the largest long and use zero-based ranks below that ceiling.

## Regression check

Select both square routes, reject rank two and retrieve a high rank on a saturated open grid.

Run `bash check RankTest`. The [fixture and assertions](../../test/RankTest.java) exercise this choice.

[Verification record](../verification/67-Rank.md)
