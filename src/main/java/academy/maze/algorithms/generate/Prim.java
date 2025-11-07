package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Prim implements Generator {
    private static final Random random = new Random(System.currentTimeMillis());

    private boolean generateManhattanPath = false;

    public Prim() {}

    public Prim(boolean gen) {
        generateManhattanPath = gen;
    }

    @Override
    public Maze generate(int height, int width) {

        height = Math.max(height, 3);
        width = Math.max(width, 3);

        if (height % 2 == 0) {
            height++;
        }
        width = 2 * width + 1;

        CellType[][] cells = new CellType[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                cells[r][c] = CellType.WALL;
            }
        }
        int cellRows = Math.max(1, (height - 1) / 2);
        int cellCols = Math.max(1, (width - 1) / 2);
        int startR = 2 * random.nextInt(cellRows) + 1;
        int startC = 2 * random.nextInt(cellCols) + 1;
        cells[startR][startC] = CellType.PATH;
        List<int[]> walls = new ArrayList<>();
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] d : dirs) {
            int wr = startR + d[0];
            int wc = startC + d[1];
            int nr = 2 * d[0] + startR;
            int nc = 2 * d[1] + startC;
            if (nr >= 1 && nr <= height - 2 && nc >= 1 && nc <= width - 2) {
                walls.add(new int[] {wr, wc, nr, nc});
            }
        }
        while (!walls.isEmpty()) {
            int idx = random.nextInt(walls.size());
            int[] w = walls.remove(idx);
            int wr = w[0], wc = w[1], cr = w[2], cc = w[3];
            if (cells[cr][cc] == CellType.WALL) {
                cells[wr][wc] = CellType.PATH;
                cells[cr][cc] = CellType.PATH;
                for (int[] d : dirs) {
                    int nwr = cr + d[0];
                    int nwc = cc + d[1];
                    int nnr = 2 * d[0] + cr;
                    int nnc = 2 * d[1] + cc;
                    if (nnr >= 1
                            && nnr <= height - 2
                            && nnc >= 1
                            && nnc <= width - 2
                            && cells[nnr][nnc] == CellType.WALL) {
                        walls.add(new int[] {nwr, nwc, nnr, nnc});
                    }
                }
            }
        }

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (cells[i][j] == null) {
                    cells[i][j] = CellType.WALL;
                }
            }
        }

        if (generateManhattanPath) {
            ArrayList<Point> freeChanks = new ArrayList<>();
            for (int i = 0; i < cells.length; i++) {
                for (int j = 0; j < cells[i].length; j++) {
                    if (cells[i][j] == CellType.PATH) {
                        freeChanks.add(new Point(i, j));
                    }
                }
            }

            for (Point p : freeChanks) {
                double rand = random.nextDouble();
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
        return new Maze(cells);
    }
}
