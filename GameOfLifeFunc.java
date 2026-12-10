
import java.util.stream.IntStream;

public class GameOfLifeFunc implements GameOfLifeStrategy {
    @Override
    public int[][] nextGeneration(int[][] currentgeneration){
        int rows = currentgeneration.length;
        int cols = currentgeneration[0].length;
          return IntStream.range(0, rows)
                .mapToObj(i -> IntStream.range(0, cols)
                        .map(j -> {
                            int liveNeighbors = countLiveNeighbors(currentgeneration, i, j);
                            if (currentgeneration[i][j] == 1) {
                                return (liveNeighbors == 2 || liveNeighbors == 3) ? 1 : 0;
                            } else {
                                return (liveNeighbors == 3) ? 1 : 0;
                            }
                        })
                        .toArray())
                .toArray(int[][]::new);

    }
    private int evolveCell(int currentgeneration,int liveneighbors){
        boolean isAlive = currentgeneration == 1 && (liveneighbors == 2 || liveneighbors == 3);
        boolean becomesAlive = currentgeneration == 0 && liveneighbors == 3;
        return (isAlive || becomesAlive) ? 1 : 0;

    }
    private int countLiveNeighbors(int[][] currentgeneration, int row, int col){
        int rows = currentgeneration.length;
        int cols = currentgeneration[0].length;
        return IntStream.rangeClosed(-1,1).flatMap(dr ->IntStream.rangeClosed(-1,1)
        .filter(dc ->(!(dc==0) || !(dr==0))).filter(dc -> row + dr >= 0 && row + dr < rows && col + dc >= 0 && col + dc < cols)
        .map(dc -> currentgeneration[row + dr][col + dc])).sum();
    }
       // Check grid boundaries
    private boolean isWithinBounds(
        int row, int col,
        int totalRows, int totalCols) {

        return row >= 0 &&
               row < totalRows &&
               col >= 0 &&
               col < totalCols;
    }
    
}
