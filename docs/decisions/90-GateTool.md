# Convert drawings and check direction from a single command

The original drawing reader and a labelled grid have incompatible assumptions.

Require an explicit conversion verb and keep normal map input unchanged. Offer classification, validated reversal and a source location for run failures. Read bounded regular files only.

## Regression check

Import a two-gate drawing, round-trip its trailing spaces, validate both directions and locate an overrun.

Run `bash check GateToolTest`. The [fixture and assertions](../../test/GateToolTest.java) exercise this choice.

[Verification record](../verification/90-GateTool.md)
