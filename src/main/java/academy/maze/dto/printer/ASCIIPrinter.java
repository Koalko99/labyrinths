package academy.maze.dto.printer;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;

public class ASCIIPrinter extends Printer {

    private Picture pic;
    private final Maze maze;

    public ASCIIPrinter(Maze m) {
        maze = m;
        pic = buildPicture();
    }

    private Picture buildPicture() {
        int h = maze.cells().length;
        int w = maze.cells()[0].length;
        Picture pic = new Picture(new char[h][w]);
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                pic.setChar(new Point(i, j), maze.cells()[i][j].toChar());
            }
        }
        return pic;
    }

    @Override
    public String renderMaze(Path path) {
        StringBuilder sb = new StringBuilder();

        if (path != null) {
            for (int i = 0; i < path.points().length; i++) {
                if (i != 0 && i != path.points().length - 1) {
                    pic.setChar(path.points()[i], '.');
                } else if (i == 0) {
                    pic.setChar(path.points()[i], 'O');
                } else if (i == path.points().length - 1) {
                    pic.setChar(path.points()[i], 'X');
                }
            }
        }

        for (char[] row : pic.chars()) {
            sb.append(row);
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override
    public String renderMaze() {
        StringBuilder sb = new StringBuilder();

        for (char[] row : pic.chars()) {
            sb.append(row);
            sb.append('\n');
        }
        return sb.toString();
    }
}
