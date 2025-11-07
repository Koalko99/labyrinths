package academy.maze.algorithms.solve;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;

import java.util.PriorityQueue;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.util.ArrayList;

public class BFS implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        
        CellType[][] cells = maze.cells();
        int h = cells.length;
        
        if (h == 0) {
            return new Path(new Point[0]);
        }
        
        int w = cells[0].length;
        int sx = start.x(), sy = start.y(), ex = end.x(), ey = end.y();
        
        if (sx < 0 || sx >= h || sy < 0 || sy >= w) {
            return new Path(new Point[0]);
        }
        
        if (ex < 0 || ex >= h || ey < 0 || ey >= w) {
            return new Path(new Point[0]);
        }
        
        if (Double.isInfinite(cells[sx][sy].getPrice()) || Double.isInfinite(cells[ex][ey].getPrice())) {
            return new Path(new Point[0]);
        }

        double[][] dist = new double[h][w];
        
        for (int i = 0; i < h; i++) {
            Arrays.fill(dist[i], Double.POSITIVE_INFINITY);
        }
        
        Point[][] prev = new Point[h][w];
        dist[sx][sy] = cells[sx][sy].getPrice();
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Double.compare(dist[a[0]][a[1]], dist[b[0]][b[1]]));
        pq.add(new int[]{sx, sy});
        
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        
        while (!pq.isEmpty()) {
            
            int[] cur = pq.poll();
            int x = cur[0], y = cur[1];
            double dcur = dist[x][y];
            
            if (x == ex && y == ey) {
                break;
            }
            
            if (dcur == Double.POSITIVE_INFINITY) {
                break;
            }
            
            if (dcur > dist[x][y]) {
                continue;
            }
            
            for (int[] dir : dirs) {
                int nx = x + dir[0], ny = y + dir[1];
                
                if (nx < 0 || nx >= h || ny < 0 || ny >= w) {
                    continue;
                }
                
                double price = cells[nx][ny].getPrice();
                
                if (Double.isInfinite(price)) {
                    continue;
                }
                
                double nd = dcur + price;
                
                if (nd < dist[nx][ny]) {
                    dist[nx][ny] = nd;
                    prev[nx][ny] = new Point(x, y);
                    pq.add(new int[]{nx, ny});
                }
            }
        }
        if (Double.isInfinite(dist[ex][ey])) {
            return new Path(new Point[0]);
        }
        
        List<Point> out = new ArrayList<>();
        
        for (Point p = new Point(ex, ey); p != null; p = prev[p.x()][p.y()]) {
            out.add(p);
        }
        Collections.reverse(out);
        
        return new Path(out.toArray(new Point[0]));
    }

}
