package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;

public class HuntAndKill implements Generator {

    private boolean generateManhattanPath = false;

    public HuntAndKill() {}

    public HuntAndKill(boolean gen) {
        generateManhattanPath = gen;
    }

    @Override
    public Maze generate(int height, int width) {

        java.util.Random RANDOM = new java.util.Random(System.currentTimeMillis());

        height = Math.max(height, 3);
        width = Math.max(width, 3);

        if (height % 2 == 0) {
            height++;
        }

        width = 2 * width + 1;

        CellType[][] cells = new CellType[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                cells[i][j] = CellType.WALL;
            }
        }

        boolean[][] visited = new boolean[height][width];

        int sx = 1 + ((height - 1) / 2 > 0 ? RANDOM.nextInt((height - 1) / 2) * 2 : 0);
        int sy = 1 + ((width - 1) / 2 > 0 ? RANDOM.nextInt((width - 1) / 2) * 2 : 0);

        if (sx >= height) {
            sx = 1;
        }
        if (sy >= width) {
            sy = 1;
        }

        visited[sx][sy] = true;
        cells[sx][sy] = CellType.PATH;

        int x = sx, y = sy;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (true) {
            while (true) {
                java.util.List<int[]> neigh = new java.util.ArrayList<>();
                for (int[] d : dirs) {
                    int nx = 2 * d[0] + x;
                    int ny = 2 * d[1] + y;
                    if (nx >= 1 && nx < height - 1 && ny >= 1 && ny < width - 1 && !visited[nx][ny]) neigh.add(d);
                }
                if (neigh.isEmpty()) {
                    break;
                }
                int[] d = neigh.get(RANDOM.nextInt(neigh.size()));
                int mx = x + d[0];
                int my = y + d[1];
                int nx = 2 * d[0] + x;
                int ny = 2 * d[1] + y;
                cells[mx][my] = CellType.PATH;
                visited[nx][ny] = true;
                cells[nx][ny] = CellType.PATH;
                x = nx;
                y = ny;
            }
            boolean found = false;
            for (int i = 1; i < height - 1 && !found; i++) {
                for (int j = 1; j < width - 1; j++) {
                    if (!visited[i][j]) {
                        java.util.List<int[]> vnb = new java.util.ArrayList<>();
                        for (int[] d : dirs) {
                            int ni = i + d[0] * 2;
                            int nj = j + d[1] * 2;
                            if (ni >= 1 && ni < height - 1 && nj >= 1 && nj < width - 1 && visited[ni][nj]) {
                                vnb.add(d);
                            }
                        }
                        if (!vnb.isEmpty()) {
                            int[] d = vnb.get(RANDOM.nextInt(vnb.size()));
                            int mx = i + d[0];
                            int my = j + d[1];
                            cells[mx][my] = CellType.PATH;
                            visited[i][j] = true;
                            cells[i][j] = CellType.PATH;
                            x = i;
                            y = j;
                            found = true;
                            break;
                        }
                    }
                }
            }
            if (!found) {
                break;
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
        return new Maze(cells);
    }
}
