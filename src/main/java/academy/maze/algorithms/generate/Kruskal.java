package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Kruskal implements Generator {

    private boolean generateManhattanPath = false;
    private final Random RANDOM = new Random(System.currentTimeMillis());

    public Kruskal() {}

    public Kruskal(boolean gen) {
        generateManhattanPath = gen;
    }

    @Override
    public Maze generate(int height, int width) {
        int gridRows = Math.max(3, height);
        int gridColumns = Math.max(3, width);
        
        if (gridRows % 2 == 0) {
            gridRows++;
        }
        if (gridColumns % 2 == 0) {
            gridColumns++;
        }


        CellType[][] cells = GenerateUtil.initializeCells(gridRows, gridColumns);

        int logicalRows = (gridRows - 1) / 2;
        int logicalCols = (gridColumns - 1) / 2;

        for (int cellRow = 0; cellRow < logicalRows; cellRow++) {
            for (int cellCol = 0; cellCol < logicalCols; cellCol++) {
                cells[2 * cellRow + 1][2 * cellCol + 1] = CellType.PATH;
            }
        }

        List<int[]> wallList = new ArrayList<>();
        for (int cellRow = 0; cellRow < logicalRows; cellRow++) {
            for (int cellCol = 0; cellCol < logicalCols; cellCol++) {
                int cellIndex = cellRow * logicalCols + cellCol;
                if (cellCol + 1 < logicalCols) {
                    int neighborIndex = cellRow * logicalCols + cellCol + 1;
                    wallList.add(new int[] {cellIndex, neighborIndex, 2 * cellRow + 1, 2 * cellCol + 2});
                }
                if (cellRow + 1 < logicalRows) {
                    int neighborIndex = (cellRow + 1) * logicalCols + cellCol;
                    wallList.add(new int[] {cellIndex, neighborIndex, 2 * cellRow + 2, 2 * cellCol + 1});
                }
            }
        }

        Collections.shuffle(wallList, RANDOM);

        int totalCells = logicalRows * logicalCols;
        int[] parent = new int[totalCells];
        int[] rank = new int[totalCells];
        for (int i = 0; i < totalCells; i++) {
            parent[i] = i;
        }

        for (int[] wall : wallList) {
            int a = wall[0], b = wall[1];
            int rootA = a, rootB = b;
            while (parent[rootA] != rootA) {
                parent[rootA] = parent[parent[rootA]];
                rootA = parent[rootA];
            }
            while (parent[rootB] != rootB) {
                parent[rootB] = parent[parent[rootB]];
                rootB = parent[rootB];
            }
            if (rootA == rootB) {
                continue;
            }

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }

            cells[wall[2]][wall[3]] = CellType.PATH;
        }

        if (generateManhattanPath) {
            GenerateUtil.generateManhattanElements(cells);
        }

        return new Maze(cells);
    }
}
