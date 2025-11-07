package academy.maze.dto.printer;

import java.util.Arrays;
import academy.maze.dto.Point;

public record Picture(char[][] chars) {

    public Picture {
        chars = Arrays.stream(chars)
                      .map(char[]::clone)
                      .toArray(char[][]::new);
    }

    public void setChar(Point p, char c){
        chars[p.x()][p.y()] = c;
    }
    
}