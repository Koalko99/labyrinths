package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
        
        if (width % 2 == 0) {
            width++;
        }

        CellType[][] cells = GenerateUtil.initializeCells(height, width);

        boolean[][] visited = new boolean[(height - 1) / 2][(width - 1) / 2];
        ArrayDeque<Point> stack = new ArrayDeque<>();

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

                int avgR = (r1 + r2) >>> 1;
                int avgC = (c1 + c2) >>> 1;

                avgR %= cells.length;
                avgC %= cells[0].length;

                cells[avgR][avgC] = CellType.PATH;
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

                if ((r % 2 == 0 && c % 2 != 0) || (r % 2 != 0 && c % 2 == 0)) {
                    boolean isAdjacentPath = (r % 2 == 0 && c % 2 != 0)
                            ? (cells[r - 1][c] == CellType.PATH && cells[r + 1][c] == CellType.PATH)
                            : (cells[r][c - 1] == CellType.PATH && cells[r][c + 1] == CellType.PATH);

                    if (isAdjacentPath && random.nextDouble() < LOOP_PROBABILITY) {
                        cells[r][c] = CellType.PATH;
                    }
                }
            }
        }

        if (generateManhattanPath) {
            GenerateUtil.generateManhattanElements(cells);
        }

        return new Maze(cells);
    }
}
