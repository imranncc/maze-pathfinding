# Reproduce the gate, outage and queue experiments end to end

**Passed on JDK 21.** The automated run reported `pass WalkthroughTest`. The terminal review reproduced the 30 site rows, the gate conversion and the error statuses. The cumulative suite passed all 97 test programs available for this change.

## What the check covers

Reproduce 30 work rows and the withheld tie case. Run the console walkthrough for invalid syntax, missing input, alternate gates and price-sensitive closures.

## Reproduce

Run the following from the repository root.

```sh
bash check WalkthroughTest
```

[Decision](../decisions/98-Walkthrough.md) · [Check source](../../test/WalkthroughTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/WalkthroughTest.java](../../test/WalkthroughTest.java) | `2b1af6e48a2836f15137f80b5d4d1e008ab7521b54a3ee11fa172d9b617b3103` |
| [examples/study.tsv](../../examples/study.tsv) | `aab9eaa7208d190e7051bb7c08424a4f870d3cd39bf4412bf6a8543a2bdaba41` |
| [examples/trap.map](../../examples/trap.map) | `7cd5ebc9e3add202ce6e138818f573f23af8ee5a57e7f08f0e9b9b1cc2f79602` |
| [examples/gates.txt](../../examples/gates.txt) | `c1d6e8589c28320ca3d9e423be719e1702af08da22d066b8126b510287219f42` |
| [examples/gates.map](../../examples/gates.map) | `4808629756c620b534d9a630e3bd424c161af7dab431e775b6019724a9989cd2` |
| [examples/walks.txt](../../examples/walks.txt) | `d46606c27333d77e081b54491c4242753626414a22c409317912d72643ce14d5` |
| [review](../../review) | `98207116edf397fda35f68006a418b207dee62ea5cce0cc02268c36219485011` |
