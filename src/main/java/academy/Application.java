package academy;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.printer.UnicodePrinter;
import academy.maze.utils.PointConverter;
import academy.maze.utils.UnicodeParser;
import academy.maze.dto.printer.ASCIIPrinter;
import academy.maze.dto.printer.Printer;
import academy.maze.Generator;
import academy.maze.Solver;
import academy.maze.dto.Point;
import academy.maze.algorithms.generate.DFS;
import academy.maze.algorithms.generate.HuntAndKill;
import academy.maze.algorithms.generate.Kruskal;
import academy.maze.algorithms.generate.Prim;
import academy.maze.algorithms.solve.Astar;
import academy.maze.algorithms.solve.BFS;
import academy.maze.algorithms.solve.Dijkstra;
import academy.maze.algorithms.solve.Lee;
import academy.maze.utils.File;
import academy.maze.utils.ANSIIParser;
import academy.maze.utils.Parser;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "Labyrinths", version = "Labyrinths v1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
    
    @Option(
        names = {"-a", "--algorithm"},
        description = "Solve/generation algorithm\n\n" +
                      "Supported algorithms:\n" +
                      "\tSolve:\n" +
                      "\t\t* Astar\n" +
                      "\t\t* BFS\n" +
                      "\t\t* Dijikstra\n" +
                      "\t\t* Lee\n\n" +
                      "\tGeneration:\n" +
                      "\t\t* DFS\n" +
                      "\t\t* Hunt-And-Kill\n" +
                      "\t\t* Prim\n" +
                      "\t\t* Kruskal\n",
        required = true
    )
    private String algorithm;

    @Option(
        names = {"--width"},
        description = "Width of maze"
    )
    private int width;

    @Option(
        names = {"--height"},
        description = "Height of maze"
    )
    private int height;

    @Option(
        names = {"-g", "--generate-manhattan-path"},
        description = "Generates random surfaces in random places that improve or worsen passability"
    )
    private boolean generateManhattanPath;

    @Option(
        names = {"-s", "--start"},
        description = "Starting point of the path in the labyrinth",
        converter = PointConverter.class
    )
    private Point start;

    @Option(
        names = {"-e", "--end"},
        description = "End point of the path in the labyrinth",
        converter = PointConverter.class
    )
    private Point end;

    @Option(
        names = {"-o", "--output"},
        description = "The file in which the generated maze is written",
        defaultValue = ""
    )
    private String output;

    @Option(
        names = {"-f", "--file"},
        description = "A file containing the maze for which a solution will be sought",
        defaultValue = ""
    )
    private String filePath;

    @Option(
        names = {"-u", "--unicode"},
        description = "Enable UNICODE pseudographic"
    )
    private boolean unicodeGraphic;

    @Parameters(
        paramLabel = "<type>",
        description = "Type of work, maze generation (generate) or maze solving (solve)"
    )
    private String generationType;

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());
        try {
            cmd.parseArgs(args);
            int exitCode = cmd.execute(args);
            System.exit(exitCode);
        } catch (CommandLine.ParameterException e) {
            if (e.getCause() instanceof CommandLine.TypeConversionException) {
                System.err.println(e.getCause().getMessage());
            } else {
                System.err.println(e.getMessage());
            }
            System.exit(1);
        }
    }

    @Override
    public void run() {
        if (generationType.equalsIgnoreCase("generate")){

            Generator gen = null;

            switch (algorithm.toLowerCase()) {
                case "dfs":
                    gen = new DFS(generateManhattanPath);
                    break;
                
                case "prim":
                    gen = new Prim(generateManhattanPath);
                    break;
                case "hunt-and-kill":
                    gen = new HuntAndKill(generateManhattanPath);
                    break;
                case "kruskal":
                    gen = new Kruskal(generateManhattanPath);
                    break;
                default:
                    System.err.println("Cannot find this algorithm");
                    return;
            }

            Maze maze = gen.generate(width, height);
            Printer printer = unicodeGraphic ? new UnicodePrinter(maze) : new ASCIIPrinter(maze);

            if (!output.isEmpty()){
                File.writeFile(output, printer.renderMaze());
            } else {
                System.out.println(printer.renderMaze());
            }

        } else if (generationType.equalsIgnoreCase("solve")) {

            Solver solver = null;
            
            switch (algorithm.toLowerCase()) {
                case "astar":
                    solver = new Astar();
                    break;
            
                case "dijkstra":
                    solver = new Dijkstra();
                    break;
                    
                case "bfs":
                    solver = new BFS();
                    break;

                case "lee":
                    solver = new Lee();
                    break;

                default:
                    System.err.println("Cannot find this algorithm");
                    return;
            }
            
            Maze maze = null;
            
            if (!filePath.isEmpty()){
                String stringPicture = File.readFile(filePath);
                Parser parser = new ANSIIParser();
                if (!parser.canParse(stringPicture)){
                    parser = new UnicodeParser();
                    if (!parser.canParse(stringPicture)){
                        System.err.println("Cannot parse maze from this file");
                        return;
                    }
                }
                maze = parser.parse(stringPicture);
            } else {
                System.out.println("File path is missing");
                System.exit(0);
            }
            
            Path path = solver.solve(maze, start, end);
            Printer printer = unicodeGraphic ? new UnicodePrinter(maze) : new ASCIIPrinter(maze);
            
            if (!output.isEmpty()){
                File.writeFile(output, printer.renderMaze(path));
            } else {
                System.out.println(printer.renderMaze(path));
            }

        }
    }

}
