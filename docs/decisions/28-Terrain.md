# Vary entry tolls independently of maze topology

Changing the maze when changing prices confounds algorithm comparisons.

Assign a reproducible digit to each ordinary floor cell. Use a separate seed for terrain so the same walls support multiple experiments. A ceiling of one recovers unit weights.

## How to challenge the choice

Preserve every endpoint and wall, hold step distance fixed, and compare forward and reverse prices across 24 terrains.

Run `bash check TerrainTest`. See [the test](../../test/TerrainTest.java) for the fixture and assertion.

[Verification record](../verification/28-Terrain.md)
