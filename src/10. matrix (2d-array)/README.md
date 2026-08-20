# 10. Matrix (2D Array)

## Key Concepts

- `matrix[row][col]` — row-major order
- Dimensions: `int rows = matrix.length`, `int cols = matrix[0].length`
- 4-directional traversal: up, down, left, right
- 8-directional traversal: includes diagonals

## Direction Arrays

```java
int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}}; // 4-directional

for (int[] d : dirs) {
    int nr = r + d[0];
    int nc = c + d[1];
    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
        // valid cell
    }
}
```

## Common Operations

- **Rotate 90°** — transpose then reverse rows
- **Spiral traversal** — track 4 boundaries
- **BFS on grid** — flood fill, shortest path
- **DFS on grid** — connected components, islands

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Spiral Matrix | LC 54 | Medium | [Q01_SpiralMatrix.java](Q01_SpiralMatrix.java) |
| 2 | Transpose Matrix | LC 867 | Easy | [Q02_TransposeMatrix.java](Q02_TransposeMatrix.java) |
| 3 | Rotate Image (90°) | LC 48 | Medium | [Q03_RotateImage.java](Q03_RotateImage.java) |

## Reference

[DSA-Java-Revision-Guide.md § 10. Matrix Data Structure and Algorithms](../../DSA-Java-Revision-Guide.md#10-matrix-data-structure-and-algorithms)
