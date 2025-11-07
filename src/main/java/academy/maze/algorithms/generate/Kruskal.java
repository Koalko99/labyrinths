package academy.maze.algorithms.generate;

import academy.maze.Generator;
import academy.maze.dto.Maze;
import academy.maze.dto.CellType;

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
        if (gridRows % 2 == 0) {
            gridRows++;
        }
            
        int gridColumns = 2*Math.max(3, width)+1;

        CellType[][] cells = new CellType[gridRows][gridColumns];
        for (int row=0; row<gridRows; row++) {
            for (int col=0; col<gridColumns; col++){
                cells[row][col] = CellType.WALL;
            }
        }

        int logicalRows = (gridRows-1)/2;
        int logicalCols = Math.max(3, width);;

        for (int cellRow=0; cellRow<logicalRows; cellRow++){
            for (int cellCol=0; cellCol<logicalCols; cellCol++){
                cells[2*cellRow+1][2*cellCol+1] = CellType.PATH;
            }
        }
        List<int[]> wallList = new ArrayList<>();
        for (int cellRow=0; cellRow<logicalRows; cellRow++) {
            for (int cellCol=0; cellCol<logicalCols; cellCol++) {
                int cellIndex = cellRow * logicalCols + cellCol;
                if (cellCol+1 < logicalCols) {
                    int neighborIndex = cellRow*logicalCols + (cellCol+1);
                    wallList.add(new int[]{cellIndex, neighborIndex, 2*cellRow+1, 2*cellCol+2});
                }
                if (cellRow+1 < logicalRows) {
                    int neighborIndex = (cellRow+1)*logicalCols+cellCol;
                    wallList.add(new int[]{cellIndex, neighborIndex, 2*cellRow+2, 2*cellCol+1});
                }
            }
        }

        Collections.shuffle(wallList, RANDOM);

        int totalCells = logicalRows * logicalCols;
        int[] parent = new int[totalCells];
        int[] rank = new int[totalCells];
        for (int i=0; i<totalCells; i++) {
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
            }
            
            else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            }
            
            else { 
                parent[rootB] = rootA;
                rank[rootA]++; 
            }
            
            cells[wall[2]][wall[3]] = CellType.PATH;
        }

        if (generateManhattanPath) {
            for (int i = 0; i < gridRows; i++) {
                for (int j = 0; j < gridColumns; j++) {
                    if (cells[i][j] != CellType.PATH) continue;
                    double r = RANDOM.nextDouble();
                    if (r < 0.05) {
                        cells[i][j] = CellType.COIN;
                    }
                    else if (r < 0.15) {
                        cells[i][j] = CellType.SAND;
                    }
                    else if (r < 0.2) {
                        cells[i][j] = CellType.GPATH;
                    }
                    else if (r < 0.25) {
                        cells[i][j] = CellType.MUD;
                    }
                }
            }
        }

        return new Maze(cells);
    }
}
