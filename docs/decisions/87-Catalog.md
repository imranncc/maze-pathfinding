# Run matched warehouse, courtyard and spanning-tree trials

A single seed cannot separate the effects of topology and terrain.

Pair two tree algorithms across eight seeds. Add a looped family with shared dimensions, matched warehouse tolls and a bottleneck control. Retain each result by stable ID for independent reruns.

## Regression check

Require 30 unique rows with equal floor counts for both tree families and one looped grid per seed. Check repeatability.

Run `bash check CatalogTest`. The [fixture and assertions](../../test/CatalogTest.java) exercise this choice.

[Verification record](../verification/87-Catalog.md)
