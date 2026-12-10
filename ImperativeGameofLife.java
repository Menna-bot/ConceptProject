class ImperativeGameOfLife implements GameOfLifeStrategy {
    @Override
    public int[][] nextGeneration(int[][] currentGeneration) {

        int rows = currentGeneration.length;
        int cols = currentGeneration[0].length;

        int[][] nextGen = new int[rows][cols];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                int liveNeighbors =
                    countLiveNeighbors(currentGeneration, i, j);

                if (currentGeneration[i][j] == 1) {

                    nextGen[i][j] =
                        (liveNeighbors == 2 || liveNeighbors == 3) ? 1 : 0;

                } else {

                    nextGen[i][j] =
                        (liveNeighbors == 3) ? 1 : 0;
                }
            }
        }

        return nextGen;
    }

    // Count live neighbors using nested loops
    private int countLiveNeighbors(int[][] grid, int row, int col) {

        int count = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = -1; i <= 1; i++) {

            for (int j = -1; j <= 1; j++) {

                // Skip the current cell
                if (i == 0 && j == 0) {
                    continue;
                }

                int neighborRow = row + i;
                int neighborCol = col + j;

                // Check boundaries
                if (neighborRow >= 0 && neighborRow < rows &&
                    neighborCol >= 0 && neighborCol < cols) {

                    count += grid[neighborRow][neighborCol];
                }
            }
        }

        return count;
    }
}
