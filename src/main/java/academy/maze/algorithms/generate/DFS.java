package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

public class DFS implements Generator {

    private static final Random random = new Random(System.currentTimeMillis());
    private static final double LOOP_PROBABILITY = 0.08;

    private boolean generateManhattanPath = false;

    public DFS() {}

    public DFS(boolean gen) {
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

        boolean[][] visited = new boolean[(height - 1) / 2][(width - 1) / 2];
        Stack<Point> stack = new Stack<>();

        int startR = random.nextInt(visited.length);
        int startC = random.nextInt(visited[0].length);
        visited[startR][startC] = true;
        cells[2 * startR + 1][2 * startC + 1] = CellType.PATH;
        stack.push(new Point(startR, startC));

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!stack.isEmpty()) {
            Point cur = stack.peek();
            List<Point> neighbours = new ArrayList<>();
            for (int[] d : dirs) {
                int nr = cur.x() + d[0];
                int nc = cur.y() + d[1];
                if (nr >= 0 && nr < visited.length && nc >= 0 && nc < visited[0].length && !visited[nr][nc]) {
                    neighbours.add(new Point(nr, nc));
                }
            }

            if (!neighbours.isEmpty()) {
                Point next = neighbours.get(random.nextInt(neighbours.size()));

                int r1 = 2 * cur.x() + 1;
                int c1 = 2 * cur.y() + 1;
                int r2 = 2 * next.x() + 1;
                int c2 = 2 * next.y() + 1;

                cells[(r1 + r2) / 2][(c1 + c2) / 2] = CellType.PATH;
                cells[r2][c2] = CellType.PATH;
                visited[next.x()][next.y()] = true;
                stack.push(next);
            } else {
                stack.pop();
            }
        }

        for (int r = 1; r < height - 1; r++) {
            for (int c = 1; c < width - 1; c++) {
                if (cells[r][c] != CellType.WALL) {
                    continue;
                }
                if (r % 2 == 0 && c % 2 == 1) {
                    if (cells[r - 1][c] == CellType.PATH
                            && cells[r + 1][c] == CellType.PATH
                            && random.nextDouble() < LOOP_PROBABILITY) {
                        cells[r][c] = CellType.PATH;
                    }
                }
                if (r % 2 == 1 && c % 2 == 0) {
                    if (cells[r][c - 1] == CellType.PATH
                            && cells[r][c + 1] == CellType.PATH
                            && random.nextDouble() < LOOP_PROBABILITY) {
                        cells[r][c] = CellType.PATH;
                    }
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
