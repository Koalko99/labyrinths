package academy.maze.algorithms.solve;

import academy.maze.Solver;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.dto.CellType;

import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Lee implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        CellType[][] cells = maze.cells();
        if (cells == null || cells.length == 0 || cells[0].length == 0) {
            return new Path(new Point[0]);
        }

        int rows = cells.length;
        int columns = cells[0].length;

        int startRow = start.x();
        int startColumn = start.y();
        int endRow = end.x();
        int endColumn = end.y();

        if (startRow < 0 || startRow >= rows || startColumn < 0 || startColumn >= columns) {
            return new Path(new Point[0]);
        }
        
        if (endRow < 0 || endRow >= rows || endColumn < 0 || endColumn >= columns) {
            return new Path(new Point[0]);
        }
        
        if (cells[startRow][startColumn] == CellType.WALL) {
            return new Path(new Point[0]);
        }
        
        if (cells[endRow][endColumn] == CellType.WALL) {
            return new Path(new Point[0]);
        }

        int totalCells = rows * columns;
        double[] distance = new double[totalCells];
        int[] previous = new int[totalCells];
        boolean[] visited = new boolean[totalCells];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        int startIndex = startRow * columns + startColumn;
        int endIndex = endRow * columns + endColumn;

        distance[startIndex] = cells[startRow][startColumn].getPrice();

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(i -> distance[i]));
        priorityQueue.add(startIndex);

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!priorityQueue.isEmpty()) {
            int currentIndex = priorityQueue.poll();
            if (visited[currentIndex]) {
                continue;
            }
            visited[currentIndex] = true;
            if (currentIndex == endIndex) {
                break;
            }

            int currentRow = currentIndex / columns;
            int currentColumn = currentIndex % columns;

            for (int direction=0; direction<4; direction++) {
                int neighborRow = currentRow + dRow[direction];
                int neighborColumn = currentColumn + dCol[direction];
                
                if (neighborRow < 0 || neighborRow >= rows || neighborColumn < 0 || neighborColumn >= columns) {
                    continue;
                }
                CellType neighborType = cells[neighborRow][neighborColumn];
                
                if (neighborType == CellType.WALL) {
                    continue;
                }

                int neighborIndex = neighborRow * columns + neighborColumn;
                double newDistance = distance[currentIndex] + neighborType.getPrice();
                if (newDistance < distance[neighborIndex]) {
                    distance[neighborIndex] = newDistance;
                    previous[neighborIndex] = currentIndex;
                    priorityQueue.add(neighborIndex);
                }
            }
        }

        if (distance[endIndex] == Double.POSITIVE_INFINITY) {
            return new Path(new Point[0]);
        }

        List<Point> reversedPath = new ArrayList<>();
        int cursor = endIndex;
        while (cursor != -1) {
            int pathRow = cursor / columns;
            int pathColumn = cursor % columns;
            reversedPath.add(new Point(pathRow, pathColumn));
            cursor = previous[cursor];
        }

        Point[] resultPoints = new Point[reversedPath.size()];
        for (int i=0; i<reversedPath.size(); i++) {
            resultPoints[i] = reversedPath.get(reversedPath.size()-i-1);
        }

        return new Path(resultPoints);
    }

}
