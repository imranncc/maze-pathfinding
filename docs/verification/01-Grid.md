# Parse bounded terrain maps with explicit endpoints

**Passed on JDK 21.** The automated run reported `pass GridTest`. The suite contained 1 test program at this point.

## What the check covers

Accept CRLF, reject ragged rows, duplicates, missing endpoints, zero and oversized maps.

## Reproduce

Run the following from the repository root.

```sh
bash check GridTest
```

[Decision](../decisions/01-Grid.md) · [Check source](../../test/GridTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Grid.java](../../src/Grid.java) | `eaeb4789d5ea50a83330f2d2ac5461d5c9c6266c41f284f6fde7d4e4b513cce6` |
| [test/GridTest.java](../../test/GridTest.java) | `e8a6153aceb2ebb6a95d6650aee82550d88ab988b9bf72053fe09e95aa234d6e` |
| [test/Checks.java](../../test/Checks.java) | `ef120825ea596915666e173b33f4e95091acdab8773b8626f078c027b1ff7992` |
| [check](../../check) | `a0064f5ebe363b0c96d5df5e64da3b4459ba9891ca03d9e76df4f10e153de3d1` |
