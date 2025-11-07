package academy.maze.algorithms.generate;

import academy.maze.dto.CellType;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Random;

public class GenerateUtil {

    private static final Random RANDOM = new Random(System.currentTimeMillis());

    public static CellType[][] initializeCells(int height, int width) {
        CellType[][] cells = new CellType[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                cells[r][c] = CellType.WALL;
            }
        }
        return cells;
    }

    public static void generateManhattanElements(CellType[][] cells) {
        ArrayList<Point> freeChanks = new ArrayList<>();
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (cells[i][j] == CellType.PATH) {
                    freeChanks.add(new Point(i, j));
                }
            }
        }
        for (Point p : freeChanks) {
            double rand = RANDOM.nextDouble();
            if (rand < 0.05) {
                cells[p.x()][p.y()] = CellType.COIN;
            } else if (rand < 0.15) {
                cells[p.x()][p.y()] = CellType.SAND;
            } else if (rand < 0.2) {
                cells[p.x()][p.y()] = CellType.GPATH;
            } else if (rand < 0.25) {
                cells[p.x()][p.y()] = CellType.MUD;
            }
        }
    }
}
