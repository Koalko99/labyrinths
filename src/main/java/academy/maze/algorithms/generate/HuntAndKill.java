package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import java.util.Random;

public class HuntAndKill implements Generator {

    private boolean generateManhattanPath = false;
    private Random RANDOM = new Random(System.currentTimeMillis());

    public HuntAndKill() {}

    public HuntAndKill(boolean gen) {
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
                ArrayList<int[]> neigh = new ArrayList<>();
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
                        ArrayList<int[]> vnb = new ArrayList<>();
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
                GenerateUtil.generateManhattanElements(cells);
            }
        }
        return new Maze(cells);
    }
}
