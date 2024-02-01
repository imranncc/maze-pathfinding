# Vary entry tolls independently of maze topology

**Passed on JDK 21.** The automated run reported `pass TerrainTest`. The cumulative suite passed all 27 test programs available for this change.

## What the check covers

Preserve every endpoint and wall, hold step distance fixed, and compare forward and reverse prices across 24 terrains.

## Reproduce

Run the following from the repository root.

```sh
bash check TerrainTest
```

[Decision](../decisions/28-Terrain.md) · [Check source](../../test/TerrainTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Terrain.java](../../src/Terrain.java) | `c1c39dc61c260efdbb032be9f4ba8942df5f6e8f094c4b9d68ea692016ec2568` |
| [test/TerrainTest.java](../../test/TerrainTest.java) | `9c5c7c4ee23ca2b15dbd8b106acf6a92025e869e1209880b7690bf07e640b42e` |
