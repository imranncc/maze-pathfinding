# Select a shortest route by rank without listing every route

**Passed on JDK 21.** The automated run reported `pass RankTest`. The cumulative suite passed all 66 test programs available for this change.

## What the check covers

Select both square routes, reject rank two and retrieve a high rank on a saturated open grid.

## Reproduce

Run the following from the repository root.

```sh
bash check RankTest
```

[Decision](../decisions/67-Rank.md) · [Check source](../../test/RankTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/RankTest.java](../../test/RankTest.java) | `35398f3fc80c3869304df94d7902b68710b4c5280884a2a5af8ecba6ccd84e7d` |
| [src/Search.java](../../src/Search.java) | `69fc77e042d5630cbfe7f4b639b17581719452778c4c7b2ab9cce0e8a2372233` |
