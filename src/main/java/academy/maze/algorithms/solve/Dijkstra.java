package academy.maze.algorithms.solve;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        CellType[][] cells = maze.cells();

        if (cells == null || cells.length == 0) {
            return null;
        }
        int rows = cells.length;
        int cols = cells[0].length;

        if (!inBounds(start, rows, cols) || !inBounds(end, rows, cols)) {
            return null;
        }

        int startIdx = start.x() * cols + start.y();
        int goalIdx = end.x() * cols + end.y();
        int n = rows * cols;

        double[] dist = new double[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(prev, -1);

        if (Double.isInfinite(cells[start.x()][start.y()].getPrice())) {
            return null;
        }
        if (Double.isInfinite(cells[end.x()][end.y()].getPrice())) {
            return null;
        }

        dist[startIdx] = cells[start.x()][start.y()].getPrice();

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingDouble(i -> dist[i]));
        pq.add(startIdx);

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!pq.isEmpty()) {
            int u = pq.poll();
            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            if (u == goalIdx) {
                break;
            }
            int ux = u / cols;
            int uy = u % cols;

            for (int k = 0; k < 4; k++) {
                int vx = ux + dx[k];
                int vy = uy + dy[k];

                if (!inBounds(new Point(vx, vy), rows, cols)) {
                    continue;
                }
                CellType type = cells[vx][vy];
                double price = type.getPrice();
                if (Double.isInfinite(price)) {
                    continue;
                }
                int v = vx * cols + vy;
                double alt = dist[u] + price;
                if (alt < dist[v]) {
                    dist[v] = alt;
                    prev[v] = u;
                    pq.add(v);
                }
            }
        }

        if (Double.isInfinite(dist[goalIdx])) {
            return null;
        }

        List<Point> rev = new ArrayList<>();
        int cur = goalIdx;
        while (cur != -1) {
            int cx = cur / cols;
            int cy = cur % cols;
            rev.add(new Point(cx, cy));
            if (cur == startIdx) {
                break;
            }
            cur = prev[cur];
        }

        Collections.reverse(rev);
        Point[] points = rev.toArray(new Point[0]);
        return new Path(points);
    }

    private static boolean inBounds(Point p, int rows, int cols) {
        return p.x() >= 0 && p.x() < rows && p.y() >= 0 && p.y() < cols;
    }
}
