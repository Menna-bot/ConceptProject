
import java.util.Arrays;

public class GameofLife {

    public static void main(String[] args) {

        int[][] initialGrid = {
            {0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0}
        };

        System.out.println("=== Initial Generation ===");
        printGrid(initialGrid);

        // Create objects
        GameOfLifeStrategy imperative =
            new ImperativeGameOfLife();

        GameOfLifeStrategy functional =
            new GameOfLifeFunc();

        // Imperative
        int[][] imperativeResult =
            imperative.nextGeneration(initialGrid);

        System.out.println("=== Imperative Approach ===");
        printGrid(imperativeResult);

        // Functional
        int[][] functionalResult =
            functional.nextGeneration(initialGrid);

        System.out.println("=== Functional Approach ===");
        printGrid(functionalResult);

        // Compare results
        System.out.println("Are results equal? " +
            Arrays.deepEquals(imperativeResult, functionalResult));
    }

    private static void printGrid(int[][] grid) {

        Arrays.stream(grid)
            .map(Arrays::toString)
            .forEach(System.out::println);

        System.out.println();
    }
}
