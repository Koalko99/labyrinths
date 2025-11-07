package academy.maze.utils;

import academy.maze.dto.Point;
import picocli.CommandLine.ITypeConverter;
import picocli.CommandLine.TypeConversionException;

public class PointConverter implements ITypeConverter<Point> {
    @Override
    public Point convert(String value) {
        String[] parts = value.split(",");
        if (parts.length != 2) {
            throw new TypeConversionException(
                "Invalid point format: " + value + ", expected format: x,y"
            );
        }
        try {
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new TypeConversionException(
                "Coordinates must be integers: " + value
            );
        }
    }
}