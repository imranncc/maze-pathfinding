# Differentially check compact syntax including malformed counts

**Passed on JDK 21.** The automated run reported `pass GrammarTest`. The cumulative suite passed all 44 test programs available for this change.

## What the check covers

Enumerate 19,608 strings of length zero through five from seven symbols. Reject a split count even when the adjacent tokens would otherwise be valid.

## Reproduce

Run the following from the repository root.

```sh
bash check GrammarTest
```

[Decision](../decisions/45-Grammar.md) · [Check source](../../test/GrammarTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/GrammarTest.java](../../test/GrammarTest.java) | `73e4385820ca072c2f6501184a0a001004190f7250a0b619700d08daba38edc9` |
