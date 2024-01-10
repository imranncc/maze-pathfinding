# Command contract

Use a regular local file. Read an ASCII rectangle of 1–65,536 cells. Use LF or CRLF and at most one final newline. Spaces and empty rows are invalid. Supply exactly one S and E. A dot is open, # blocks entry and digits 1 through 9 set entry cost. Re-entering S costs one. The first position is free. A boundary blocks movement. Endpoints may lie inside the map.

The initial heading is east. F advances one cell. R and L turn 90 degrees in place. Prefix an instruction with a positive decimal count without leading zeroes. Separate tokens with optional ASCII spaces. Quote a spaced route as one argument. The decoder accepts up to 786,432 expanded commands and three times as many raw characters. The shell may impose a smaller argument limit. A valid walk ends exactly on first arrival at E.

| Invocation after maze.Main | Standard output |
| --- | --- |
| compare MAP | Tab-separated method, moves, turns, cost, route. Missing metrics are dashes. |
| verify MAP ROUTE | One line containing valid and three named integer metrics. |
| draw MAP ROUTE | Straight runs use - and vertical bars. Corners use +, reversals U and revisits *. S and E take priority. |

A stopped wall search exhausted its local rule. Unreachable means the full search exhausted the component. Both are ordinary comparison results. Success returns 0. Usage, malformed input and invalid walks return 2. File read errors return 3. Diagnostics use standard error. Command numbers are one-based after expansion.

Java callers construct a maze.Grid from text. Grid cell indices are row-major from zero. Pass valid open cells to next with headings east, south, west and north numbered 0 through 3. Each solve(Grid) returns a compact string or null on exhaustion. Use Replay.verify(grid, route) to obtain immutable visited indices and metrics. Invalid maps and routes raise IllegalArgumentException.
