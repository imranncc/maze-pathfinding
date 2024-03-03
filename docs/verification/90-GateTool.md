# Convert drawings and check direction from a single command

**Passed on JDK 21.** The automated run reported `pass GateToolTest`. The cumulative suite passed all 89 test programs available for this change.

## What the check covers

Import a two-gate drawing, round-trip its trailing spaces, validate both directions and locate an overrun.

## Reproduce

Run the following from the repository root.

```sh
bash check GateToolTest
```

[Decision](../decisions/90-GateTool.md) · [Check source](../../test/GateToolTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Bench.java](../../src/Bench.java) | `4f28c38bb117bca7e21a08c26afe55cb7c7d70eac3e5992275e8c00c6628a3cd` |
| [test/GateToolTest.java](../../test/GateToolTest.java) | `f02725a1a475b030f4834a9404af4fce5fb8149a9ba3e1e52ba1230a588eff16` |
