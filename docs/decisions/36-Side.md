# Import space-delimited mazes without trimming edge gates

Trailing spaces can carry the only exit. Automatic whitespace cleanup silently closes that gate.

Use an explicit import mode with solid top and bottom rows. Only space and # are legal. Require exactly one gate per side and preserve the original width.

## Regression check

Open a CRLF layout with a trailing space. Reject duplicate gates, open corners and truncated rows.

Run `bash check SideTest`. The [fixture and assertions](../../test/SideTest.java) exercise this choice.

[Verification record](../verification/36-Side.md)
