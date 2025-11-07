package academy.maze.utils;

import academy.maze.dto.Maze;

public abstract class Parser {
    
    public abstract boolean canParse(String str);

    public abstract Maze parse(String str);

}
