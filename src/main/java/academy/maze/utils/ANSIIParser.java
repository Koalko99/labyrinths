package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.printer.Picture;

public class ANSIIParser extends Parser {

    @Override
    public Maze parse(String str) {

        Picture data = stringToPicture(str);

        char[][] matrix = data.chars();
        CellType[][] result = new CellType[matrix.length][matrix[0].length];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                for (CellType ct : CellType.values()) {
                    if (ct.toChar() == matrix[i][j]) {
                        result[i][j] = ct;
                        break;
                    }
                }
            }
        }
        return new Maze(result);
    }

    @Override
    public boolean canParse(String str) {

        boolean answear = true;

        String[] arr = str.split("\n");

        if (arr.length < 3
                || !arr[0].equals("#".repeat(arr[0].length()))
                || !arr[arr.length - 1].equals("#".repeat(arr[0].length()))) {
            answear = false;
        }

        for (int i = 1; i < arr.length - 1 && answear; i++) {
            if (arr[i].charAt(0) != '#' || arr[i].charAt(arr[i].length() - 1) != '#') {
                answear = false;
                break;
            }
        }

        return answear;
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
