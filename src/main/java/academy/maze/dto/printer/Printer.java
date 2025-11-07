package academy.maze.dto.printer;

import academy.maze.dto.Path;

public abstract class Printer {

    public abstract String renderMaze(Path path);

    public abstract String renderMaze();
}
