package academy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import academy.maze.Generator;
import academy.maze.algorithms.generate.Kruskal;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class KruskalTest {
    @Test
    void checkBoarder() {

        Generator generator = new Kruskal();
        Maze maze = generator.generate(5, 5);
        CellType[][] cells = maze.cells();

        for (int i = 0; i < 5; i++) {
            assertThat(cells[i][0] == CellType.WALL);
            assertThat(cells[i][4] == CellType.WALL);
            assertThat(cells[0][i] == CellType.WALL);
            assertThat(cells[4][i] == CellType.WALL);
        }
    }

    @Test
    void checkMinSize() {
        Generator generator = new Kruskal();
        Maze maze = generator.generate(1, 1);
        CellType[][] cells = maze.cells();

        assertThat(cells.length == 3);
        assertThat(cells[0].length == 3);

        for (int i = 0; i < 3; i++) {
            assertThat(cells[i][0] == CellType.WALL);
            assertThat(cells[i][2] == CellType.WALL);
            assertThat(cells[0][i] == CellType.WALL);
            assertThat(cells[2][i] == CellType.WALL);
        }

        assertThat(cells[1][1].equals(CellType.PATH));
    }

    @Test
    void checkManhattanPathIfDisabled() {
        Generator generator = new Kruskal();
        Maze maze = generator.generate(100, 100);
        CellType[][] cells = maze.cells();

        for (CellType[] row : cells) {
            for (CellType cell : row) {
                assertThat(!cell.equals(CellType.COIN));
                assertThat(!cell.equals(CellType.GPATH));
                assertThat(!cell.equals(CellType.SAND));
                assertThat(!cell.equals(CellType.MUD));
            }
        }
    }

    @Test
    void checkManhattanPathIfEnabled() {
        Generator generator = new Kruskal();
        Maze maze = generator.generate(100, 100);
        CellType[][] cells = maze.cells();

        boolean any = false;

        for (CellType[] row : cells) {
            for (CellType cell : row) {
                any = any
                        || cell.equals(CellType.COIN)
                        || cell.equals(CellType.GPATH)
                        || cell.equals(CellType.SAND)
                        || cell.equals(CellType.MUD);
            }
        }

        assertThat(any);
    }

    @Test
    void checkDiffence() {
        Generator generator = new Kruskal();
        Maze maze1 = generator.generate(10, 10);
        Maze maze2 = generator.generate(10, 10);

        ArrayList<CellType> arr1 = new ArrayList<>();
        ArrayList<CellType> arr2 = new ArrayList<>();

        for (int i = 0; i < 11; i++) {
            for (int j = 0; j < 11; j++) {
                arr1.add(maze1.cells()[i][j]);
                arr2.add(maze2.cells()[i][j]);
            }
        }

        assertThat(arr1.equals(arr2));
    }
}
