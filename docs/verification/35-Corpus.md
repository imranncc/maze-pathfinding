# Pin the paired search experiment and its counterexamples

**Passed on JDK 21.** The automated run reported `pass CorpusTest`. The terrain experiment also reproduced the 24 data rows and the seed map. The cumulative suite passed all 34 test programs available for this change.

## What the check covers

Reproduce both files, verify settlements and check that the weighted group has more guided insertions. Exercise exit codes in the shell walkthrough.

## Reproduce

Run the following from the repository root.

```sh
bash check CorpusTest
```

[Decision](../decisions/35-Corpus.md) · [Check source](../../test/CorpusTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CorpusTest.java](../../test/CorpusTest.java) | `04d3354b2534171e1d18c811ad54a5138248476176058c564bafca5347a72aaf` |
| [examples/results.tsv](../../examples/results.tsv) | `2aa2e6b087617c807e7fc4c38ec3e805c4b5109824f35f4e7d3638e4e231bb3b` |
| [examples/seed.map](../../examples/seed.map) | `c6a3e6fff07c62d569c3ee1719fa204a0614c28641f849c96f11e944c9d41aa4` |
| [examples/detour.txt](../../examples/detour.txt) | `d540d3f2a7938f9ec307a10936e36e7f05549e7b38b2f7be72f210536319f5c8` |
| [experiment](../../experiment) | `883ff08130c955f07aae83372092e704a1a60e08f3731f988dea83f745de3675` |
