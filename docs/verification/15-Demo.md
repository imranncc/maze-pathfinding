# Reproduce the toll, loop and turn trade-offs from the terminal

**Passed on JDK 21.** The terminal walkthrough matched the toll table and drawing. Invalid input returned 2 and a missing file returned 3. The cumulative suite passed all 14 test programs available for this change.

## What the check covers

Diff the toll table and overlay, check the loop and turn examples and exercise exit codes 2 and 3.

## Reproduce

Run the following from the repository root.

```sh
bash demo
```

[Decision](../decisions/15-Demo.md) · [Check source](../../demo)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [examples/toll.map](../../examples/toll.map) | `d5789e5164fedc8db48350ee864470b90bbb03a79d1571f3f50ac2d745ca7a98` |
| [examples/loop.map](../../examples/loop.map) | `4541176a00d0c4ec50ffb799f61a16a883709dacf7ab4e6b12b1ac5a762137ee` |
| [examples/bends.map](../../examples/bends.map) | `fbba22fea46a8f55dce188eb9729597fc9fb83d5326ce5155e46ea5f06ca7432` |
| [examples/toll.tsv](../../examples/toll.tsv) | `27f936d20d59bf5ff0713e6b53e4b0e8744f03a465f703abc2be28466898891c` |
| [demo](../../demo) | `cad459c5805d6e3aaf745600b7c317b8a333013f519469c716a43d2f3a8ae071` |
