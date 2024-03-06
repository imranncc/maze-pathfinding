# Decisions and verification

**Review status.** Passed results describe the previously tested revision. The revised suite awaits execution. The three changed checks are marked pending.

Each decision links to its local check. The paired record identifies the checked files and the cumulative suite available when the behavior was introduced. Later changes can extend those files. Run the focused command for a quick check or `bash check` for the current suite.

The SHA-256 values cover file bytes. The records describe automated Java 21 checks on fictional inputs. They do not establish portability or timing guarantees.

| Change | Decision | Verification |
| ---: | --- | --- |
| 1 | [Parse bounded terrain maps with explicit endpoints](decisions/01-Grid.md) | [GridTest](verification/01-Grid.md) |
| 2 | [Round-trip compact runs without unbounded expansion](decisions/02-Commands.md) | [CommandsTest](verification/02-Commands.md) |
| 3 | [Verify submitted walks independently of solver choices](decisions/03-Replay.md) | [ReplayTest](verification/03-Replay.md) |
| 4 | [Translate compass steps into replayable relative turns](decisions/04-Walk.md) | [WalkTest](verification/04-Walk.md) |
| 5 | [Stop right-hand walks when a pose repeats](decisions/05-Wall.md) | [WallTest](verification/05-Wall.md) |
| 6 | [Trace both crossings of marked passages during exploration](decisions/06-Marks.md) | [MarksTest](verification/06-Marks.md) |
| 7 | [Find shortest walks by marking cells on enqueue](decisions/07-Fewest.md) | [FewestTest](verification/07-Fewest.md) |
| 8 | [Minimize terrain cost with a distance-ordered frontier](decisions/08-Cheapest.md) | [CheapestTest](verification/08-Cheapest.md) |
| 9 | [Minimize turns among all shortest walks](decisions/09-Smooth.md) | [SmoothTest](verification/09-Smooth.md) |
| 10 | [Cross-check every small wall layout against simple paths](decisions/10-Oracle.md) | [OracleTest](verification/10-Oracle.md) |
| 11 | [Label turns and revisits on a checked route map](decisions/11-Overlay.md) | [OverlayTest](verification/11-Overlay.md) |
| 12 | [Compare replayed distances, turns and tolls across solvers](decisions/12-Compare.md) | [CompareTest](verification/12-Compare.md) |
| 13 | [Expose bounded map input, route checks and comparisons](decisions/13-Main.md) | [MainTest](verification/13-Main.md) |
| 14 | [Exercise the full cell budget without recursive search](decisions/14-Limit.md) | [LimitTest](verification/14-Limit.md) |
| 15 | [Reproduce the toll, loop and turn trade-offs from the terminal](decisions/15-Demo.md) | [demo](verification/15-Demo.md) |
| 16 | [Report row widths and invalid map coordinates](decisions/16-Location.md) | [LocationTest](verification/16-Location.md) |
| 17 | [Check every short command stream and exact run limits](decisions/17-Codec.md) | [CodecTest](verification/17-Codec.md) |
| 18 | [Translate cardinal routes without losing reversals](decisions/18-Compass.md) | [CompassTest](verification/18-Compass.md) |
| 19 | [Locate the first impossible move in expanded command space](decisions/19-Trace.md) | [TraceTest](verification/19-Trace.md) |
| 20 | [Read long routes from bounded ASCII files](decisions/20-Inspect.md) | [InspectTest](verification/20-Inspect.md) |
| 21 | [Measure A* and Dijkstra with the same queue policy](decisions/21-Frontier.md) | [FrontierTest](verification/21-Frontier.md) |
| 22 | [Compute remaining tolls by searching backward from the exit](decisions/22-Field.md) | [FieldTest](verification/22-Field.md) |
| 23 | [Count shortest walks and mark unavoidable cells](decisions/23-Choices.md) | [ChoicesTest](verification/23-Choices.md) |
| 24 | [Explain the first move that loses minimum cost](decisions/24-Regret.md) | [RegretTest](verification/24-Regret.md) |
| 25 | [Check all endpoint pairs and walls on three-by-three maps](decisions/25-Pairs.md) | [PairsTest](verification/25-Pairs.md) |
| 26 | [Generate connected tree mazes from an explicit seed](decisions/26-Carve.md) | [CarveTest](verification/26-Carve.md) |
| 27 | [Open seeded shortcuts without changing room positions](decisions/27-Braid.md) | [BraidTest](verification/27-Braid.md) |
| 28 | [Vary entry tolls independently of maze topology](decisions/28-Terrain.md) | [TerrainTest](verification/28-Terrain.md) |
| 29 | [Rotate rectangular mazes and reverse their endpoints](decisions/29-Symmetry.md) | [SymmetryTest](verification/29-Symmetry.md) |
| 30 | [Compare replay diagnostics after single-command edits](decisions/30-Perturb.md) | [PerturbTest](verification/30-Perturb.md) |
| 31 | [Distinguish an isolated start from a repeated wall walk](decisions/31-Cycle.md) | [CycleTest](verification/31-Cycle.md) |
| 32 | [Bound frontier work on maximum-area maps](decisions/32-Scale.md) | [ScaleTest](verification/32-Scale.md) |
| 33 | [Report reproducible search work beside verified route metrics](decisions/33-Trial.md) | [TrialTest](verification/33-Trial.md) |
| 34 | [Run seeded terrain and route experiments from the terminal](decisions/34-Lab.md) | [LabTest](verification/34-Lab.md) |
| 35 | [Pin the paired search experiment and its counterexamples](decisions/35-Corpus.md) | [CorpusTest](verification/35-Corpus.md) |
| 36 | [Import space-delimited mazes without trimming edge gates](decisions/36-Side.md) | [SideTest](verification/36-Side.md) |
| 37 | [Reject lossy conversions when exporting side gates](decisions/37-Export.md) | [ExportTest](verification/37-Export.md) |
| 38 | [Replay a walk from the exit facing west](decisions/38-West.md) | [WestTest](verification/38-West.md) |
| 39 | [Report when both starting directions fit the same commands](decisions/39-Either.md) | [EitherTest](verification/39-Either.md) |
| 40 | [Construct a return walk from actual visited edges](decisions/40-ReturnTrip.md) | [ReturnTripTest](verification/40-ReturnTrip.md) |
| 41 | [Index counted instructions by source and expanded position](decisions/41-RunIndex.md) | [RunIndexTest](verification/41-RunIndex.md) |
| 42 | [Map the first collision back to its counted token](decisions/42-Pinpoint.md) | [PinpointTest](verification/42-Pinpoint.md) |
| 43 | [Extract instruction intervals without expanding long runs](decisions/43-Slice.md) | [SliceTest](verification/43-Slice.md) |
| 44 | [Find the first changed instruction across different encodings](decisions/44-Difference.md) | [DifferenceTest](verification/44-Difference.md) |
| 45 | [Differentially check compact syntax including malformed counts](decisions/45-Grammar.md) | [GrammarTest](verification/45-Grammar.md) |
| 46 | [Count repeated passages independently of travel direction](decisions/46-Crossings.md) | [CrossingsTest](verification/46-Crossings.md) |
| 47 | [Remove closed excursions without inventing shortcuts](decisions/47-Erase.md) | [EraseTest](verification/47-Erase.md) |
| 48 | [Separate wasted turns from excess movement](decisions/48-Spins.md) | [SpinsTest](verification/48-Spins.md) |
| 49 | [Locate the first move that exceeds an entry budget](decisions/49-Budget.md) | [BudgetTest](verification/49-Budget.md) |
| 50 | [Complete a legal prefix with a minimum-cost suffix](decisions/50-Resume.md) | [ResumeTest](verification/50-Resume.md) |
| 51 | [Measure isolated regions and independent cycles](decisions/51-Components.md) | [ComponentsTest](verification/51-Components.md) |
| 52 | [Prune dead ends while protecting the entrance and exit](decisions/52-Peel.md) | [PeelTest](verification/52-Peel.md) |
| 53 | [Find cells whose loss disconnects the endpoints](decisions/53-Closures.md) | [ClosuresTest](verification/53-Closures.md) |
| 54 | [Quantify the detour after closing one floor cell](decisions/54-Outage.md) | [OutageTest](verification/54-Outage.md) |
| 55 | [Verify bottlenecks by removing each candidate independently](decisions/55-CutOracle.md) | [CutOracleTest](verification/55-CutOracle.md) |
| 56 | [Price every quarter-turn during route search](decisions/56-Steering.md) | [SteeringTest](verification/56-Steering.md) |
| 57 | [Find the first steering price that changes the optimum](decisions/57-SwitchPoint.md) | [SwitchPointTest](verification/57-SwitchPoint.md) |
| 58 | [Minimize toll subject to a hard move limit](decisions/58-Deadline.md) | [DeadlineTest](verification/58-Deadline.md) |
| 59 | [Enumerate nondominated move and price combinations](decisions/59-Tradeoffs.md) | [TradeoffsTest](verification/59-Tradeoffs.md) |
| 60 | [Avoid the highest single toll before minimizing moves](decisions/60-Minimax.md) | [MinimaxTest](verification/60-Minimax.md) |
| 61 | [Require a checkpoint before allowing the first exit](decisions/61-Checkpoint.md) | [CheckpointTest](verification/61-Checkpoint.md) |
| 62 | [Route with a minimum distance from walls and edges](decisions/62-Clearance.md) | [ClearanceTest](verification/62-Clearance.md) |
| 63 | [Choose where to waive one entry toll](decisions/63-Coupon.md) | [CouponTest](verification/63-Coupon.md) |
| 64 | [Cross-check route policies by enumerating simple walks](decisions/64-SmallPolicy.md) | [SmallPolicyTest](verification/64-SmallPolicy.md) |
| 65 | [Check constrained searches at their allocation boundaries](decisions/65-PolicyLimits.md) | [PolicyLimitsTest](verification/65-PolicyLimits.md) |
| 66 | [Meet two breadth-first waves on an unweighted map](decisions/66-TwoEnds.md) | [TwoEndsTest](verification/66-TwoEnds.md) |
| 67 | [Select a shortest route by rank without listing every route](decisions/67-Rank.md) | [RankTest](verification/67-Rank.md) |
| 68 | [Count minimum-cost paths through the reverse field](decisions/68-CheapCount.md) | [CheapCountTest](verification/68-CheapCount.md) |
| 69 | [Replace heap ordering with ten rotating price buckets](decisions/69-Buckets.md) | [BucketsTest](verification/69-Buckets.md) |
| 70 | [Isolate the cost of A* tie breaking](decisions/70-TiePolicy.md) | [TiePolicyTest](verification/70-TiePolicy.md) |
| 71 | [Find the fewest wall openings needed to connect two rooms](decisions/71-Breach.md) | [BreachTest](verification/71-Breach.md) |
| 72 | [Collapse straight and winding corridors into weighted edges](decisions/72-Corridors.md) | [CorridorsTest](verification/72-Corridors.md) |
| 73 | [Recover full walks from a compressed junction search](decisions/73-Junctions.md) | [JunctionsTest](verification/73-Junctions.md) |
| 74 | [Compare search variants with an independent distance matrix](decisions/74-GraphOracle.md) | [GraphOracleTest](verification/74-GraphOracle.md) |
| 75 | [Check ranked routes for gaps and duplicate walks](decisions/75-RankOracle.md) | [RankOracleTest](verification/75-RankOracle.md) |
| 76 | [Model warehouse aisles with a priced cross passage](decisions/76-Aisles.md) | [AislesTest](verification/76-Aisles.md) |
| 77 | [Generate long single-route switchbacks with known length](decisions/77-Switchbacks.md) | [SwitchbacksTest](verification/77-Switchbacks.md) |
| 78 | [Generate paired courtyards with optional bypass gates](decisions/78-Courtyards.md) | [CourtyardsTest](verification/78-Courtyards.md) |
| 79 | [Generate a second tree family by joining room components](decisions/79-Kruskal.md) | [KruskalTest](verification/79-Kruskal.md) |
| 80 | [Sweep a closing lane without modifying the source map](decisions/80-Barrier.md) | [BarrierTest](verification/80-Barrier.md) |
| 81 | [Rank single-cell failures by disconnection and added toll](decisions/81-OutageSweep.md) | [OutageSweepTest](verification/81-OutageSweep.md) |
| 82 | [Find toll changes that divert traffic from the direct lane](decisions/82-Reprice.md) | [RepriceTest](verification/82-Reprice.md) |
| 83 | [Check whether tree generation changes exploration effort](decisions/83-TopologyControl.md) | [TopologyControlTest](verification/83-TopologyControl.md) |
| 84 | [Stress structural predictions under every local wall edit](decisions/84-SingleFault.md) | [SingleFaultTest](verification/84-SingleFault.md) |
| 85 | [Exercise both directions of a perimeter at the size limit](decisions/85-LongRing.md) | [LongRingTest](verification/85-LongRing.md) |
| 86 | [Compare queue policies and corridor compression on one input](decisions/86-Paired.md) | [PairedTest](verification/86-Paired.md) |
| 87 | [Run matched warehouse, courtyard and spanning-tree trials](decisions/87-Catalog.md) | [CatalogTest](verification/87-Catalog.md) |
| 88 | [Record raw paired timings with rotated method order](decisions/88-Timing.md) | [TimingTest](verification/88-Timing.md) |
| 89 | [Locate maps where a queue preference stops helping](decisions/89-Crossover.md) | [CrossoverTest](verification/89-Crossover.md) |
| 90 | [Convert drawings and check direction from a single command](decisions/90-GateTool.md) | [GateToolTest](verification/90-GateTool.md) |
| 91 | [Audit multiple walks without stopping at a malformed record](decisions/91-Batch.md) | [BatchTest](verification/91-Batch.md) |
| 92 | [Explain route waste and suggest a verified continuation](decisions/92-Coach.md) | [CoachTest](verification/92-Coach.md) |
| 93 | [Show route alternatives under movement and steering limits](decisions/93-Offers.md) | [OffersTest](verification/93-Offers.md) |
| 94 | [Explain disconnections and price-sensitive closures](decisions/94-Disrupt.md) | [DisruptTest](verification/94-Disrupt.md) |
| 95 | [Compare route strategies on a required stop or clearance](decisions/95-Dispatch.md) | [DispatchTest](verification/95-Dispatch.md) |
| 96 | [Expose repeatable cases, timing samples and tie analysis](decisions/96-StudyRunner.md) | [StudyRunnerTest](verification/96-StudyRunner.md) |
| 97 | [Summarize rotated timing samples without discarding outliers](decisions/97-Quantiles.md) | [QuantilesTest](verification/97-Quantiles.md) |
| 98 | [Reproduce the gate, outage and queue experiments end to end](decisions/98-Walkthrough.md) | [WalkthroughTest](verification/98-Walkthrough.md) |
