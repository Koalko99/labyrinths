package academy.maze.dto.printer;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.CellType;
import academy.maze.dto.Point;

public class UnicodePrinter extends Printer {
    private Picture pic;
    private final Maze maze;

    private final char[] boxChars = {' ', '┤', '┬', '┐', '├', '─', '┌', '┬', '┴', '┘', '│', '┤', '└', '┴', '├', '┼'};

    private final char GOOD_PATH_SYMBOL = '░';
    private final char COIN_SYMBOL = '$';
    private final char SAND_SYMBOL = '▮';
    private final char MUD_SYMBOL = '≈';
    private final char PATH_SYMBOL = ' ';
    private final char SOLVE_PATH_SYMBOL = '•';
    private final char START = '⬤';
    private final char END = '⨉';

    public UnicodePrinter(Maze m) {
        maze = m;
        pic = buildUnicodePicture();
    }

    private Picture buildUnicodePicture() {
        int h = maze.cells().length;
        int w = maze.cells()[0].length;
        Picture pic = new Picture(new char[h][w]);
        
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                CellType cellType = maze.cells()[i][j];
                if (cellType != CellType.WALL) {
                    char symbol = getTerrainSymbol(cellType);
                    pic.setChar(new Point(i, j), symbol);
                } else {
                    char symbol = determineWallCharacter(i, j);
                    pic.setChar(new Point(i, j), symbol);
                }
            }
        }
        
        return pic;
    }

    private char getTerrainSymbol(CellType cellType) {
        switch (cellType) {
            case GPATH:
                return GOOD_PATH_SYMBOL;
            case PATH:
                return PATH_SYMBOL;
            case COIN:
                return COIN_SYMBOL;
            case SAND:
                return SAND_SYMBOL;
            case MUD:
                return MUD_SYMBOL;
            default:
                return '?';
        }
    }

    private char determineWallCharacter(int x, int y) {
        int h = maze.cells().length;
        int w = maze.cells()[0].length;

        boolean top = (x > 0) && (maze.cells()[x-1][y] == CellType.WALL);
        boolean right = (y < w-1) && (maze.cells()[x][y+1] == CellType.WALL);
        boolean bottom = (x < h-1) && (maze.cells()[x+1][y] == CellType.WALL);
        boolean left = (y > 0) && (maze.cells()[x][y-1] == CellType.WALL);
        
        int bitmask = (top ? 1 : 0) << 3 | 
                     (right ? 1 : 0) << 2 | 
                     (bottom ? 1 : 0) << 1 | 
                     (left ? 1 : 0);
        
        return boxChars[bitmask];
    }

    @Override
    public String renderMaze() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : pic.chars()) {
            for (char c : row) {
                sb.append(c);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override
    public String renderMaze(Path path) {
        StringBuilder sb = new StringBuilder();

        if (path != null){
            for (int i=0; i<path.points().length; i++){
                if (i!=0 && i != path.points().length-1){
                    pic.setChar(path.points()[i], SOLVE_PATH_SYMBOL);
                } else if (i == 0){
                    pic.setChar(path.points()[i], START);
                } else if (i == path.points().length-1){
                    pic.setChar(path.points()[i], END);
                }
            }
        }

        for (char[] row: pic.chars()) {
            sb.append(row);
            sb.append('\n');
        }
        return sb.toString();
    }

}