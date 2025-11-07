package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.printer.Picture;

public class UnicodeParser extends Parser {
    @Override
    public Maze parse(String str) {

        Picture data = stringToPicture(str);

        char[][] matrix = data.chars();
        CellType[][] result = new CellType[matrix.length][matrix[0].length];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] = convert(matrix[i][j]);
            }
        }
        return new Maze(result);
    }

    @Override
    public boolean canParse(String str) {

        Picture pic = null;

        try {
            pic = stringToPicture(str);
        } catch (Exception e) {
            return false;
        }

        char[][] matrix = pic.chars();

        int height = matrix.length;
        int width = matrix[0].length;

        if (matrix[0][0] != '┌'
                && matrix[0][width - 1] != '┐'
                && matrix[height - 1][0] != '└'
                && matrix[height - 1][width - 1] == '┘') {
            return false;
        }

        for (int i = 1; i < height - 1; i++) {
            if (matrix[i][0] != '│'
                    && matrix[i][0] != '├'
                    && matrix[i][width - 1] != '┤'
                    && matrix[i][width - 1] != '│') {
                return false;
            }
        }

        for (int i = 1; i < width - 1; i++) {
            if (matrix[0][i] != '─'
                    && matrix[height - 1][i] != '─'
                    && matrix[0][i] != '┬'
                    && matrix[height - 1][i] != '┴') {
                return false;
            }
        }

        return true;
    }

    private CellType convert(char c) {
        return switch (c) {
            case '░' -> CellType.GPATH;
            case '$' -> CellType.COIN;
            case '▮' -> CellType.SAND;
            case '≈' -> CellType.MUD;
            case ' ' -> CellType.PATH;
            default -> CellType.WALL;
        };
    }

    private Picture stringToPicture(String str) {
        String[] arr = str.split("\n");
        char[][] matrix = new char[arr.length][arr[0].length()];

        for (int i = 0; i < arr.length; i++) {
            matrix[i] = arr[i].toCharArray();
        }

        return new Picture(matrix);
    }
}
