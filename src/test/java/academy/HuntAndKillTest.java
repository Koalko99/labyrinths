package academy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import academy.maze.Generator;
import academy.maze.algorithms.generate.HuntAndKill;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class HuntAndKillTest {
    @Test
    void checkBoarder() {

        Generator generator = new HuntAndKill();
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
        Generator generator = new HuntAndKill();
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
        Generator generator = new HuntAndKill();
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
        Generator generator = new HuntAndKill();
        Maze maze = generator.generate(100, 100);
        CellType[][] cells = maze.cells();

        for (CellType[] row : cells) {
            for (CellType cell : row) {
                assertThat(cell.equals(CellType.COIN));
                assertThat(cell.equals(CellType.GPATH));
                assertThat(cell.equals(CellType.SAND));
                assertThat(cell.equals(CellType.MUD));
            }
        }
    }

    @Test
    void checkDiffence() {
        Generator generator = new HuntAndKill();
        Maze maze1 = generator.generate(10, 10);
        Maze maze2 = generator.generate(10, 10);

        ArrayList<CellType> arr1 = new ArrayList<>();
        ArrayList<CellType> arr2 = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                arr1.add(maze1.cells()[i][j]);
                arr2.add(maze2.cells()[i][j]);
            }
        }

        assertThat(arr1.equals(arr2));
    }
}
