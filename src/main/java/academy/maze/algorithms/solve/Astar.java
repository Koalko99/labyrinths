package academy.maze.algorithms.solve;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Astar implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {

        List<Point> openList = new ArrayList<>();
        openList.add(start);

        Map<Point, Double> gCost = new HashMap<>();
        gCost.put(start, 0.0);

        Map<Point, Double> hCost = new HashMap<>();
        hCost.put(start, heuristic(start, end));

        Map<Point, Point> cameFrom = new HashMap<>();

        while (!openList.isEmpty()) {
            Point current = getLowestFPoint(openList, gCost, hCost);

            if (current.equals(end)) {
                return reconstructPath(cameFrom, current);
            }

            openList.remove(current);

            for (Point neighbor : getNeighbors(current, maze)) {
                if (maze.cells()[neighbor.x()][neighbor.y()] == CellType.WALL) {
                    continue;
                }

                double tentativeGCost = gCost.get(current) + getCellCost(neighbor, maze);

                if (!gCost.containsKey(neighbor) || tentativeGCost < gCost.get(neighbor)) {
                    gCost.put(neighbor, tentativeGCost);
                    hCost.put(neighbor, heuristic(neighbor, end));
                    cameFrom.put(neighbor, current);

                    if (!openList.contains(neighbor)) {
                        openList.add(neighbor);
                    }
                }
            }
        }

        return null;
    }

    private Path reconstructPath(Map<Point, Point> cameFrom, Point current) {
        List<Point> path = new ArrayList<>();
        while (cameFrom.containsKey(current)) {
            path.add(current);
            current = cameFrom.get(current);
        }
        path.add(current);
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
    }

    private double heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    private List<Point> getNeighbors(Point point, Maze maze) {
        List<Point> neighbors = new ArrayList<>();
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        for (int[] direction : directions) {
            int newX = point.x() + direction[0];
            int newY = point.y() + direction[1];
            if (isValid(newX, newY, maze)) {
                neighbors.add(new Point(newX, newY));
            }
        }
        return neighbors;
    }

    private boolean isValid(int x, int y, Maze maze) {
        return x >= 0
                && x < maze.cells().length
                && y >= 0
                && y < maze.cells()[x].length
                && maze.cells()[x][y] != CellType.WALL;
    }

    private double getCellCost(Point point, Maze maze) {
        return maze.cells()[point.x()][point.y()].getPrice();
    }

    private Point getLowestFPoint(List<Point> openList, Map<Point, Double> gCost, Map<Point, Double> hCost) {
        Point lowestFPoint = openList.get(0);
        double lowestF = gCost.get(lowestFPoint) + hCost.get(lowestFPoint);

        for (Point point : openList) {
            double f = gCost.get(point) + hCost.get(point);
            if (f < lowestF) {
                lowestF = f;
                lowestFPoint = point;
            }
        }

        return lowestFPoint;
    }
}
