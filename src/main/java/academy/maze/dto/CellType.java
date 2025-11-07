package academy.maze.dto;

public enum CellType {
    GPATH(0.5, '*'),    // Хорошая поверхность
    WALL(Double.POSITIVE_INFINITY, '#'), // Стена
    PATH(1, ' '),     // Свободная ячейка
    COIN(0.1, '$'),     // Монетка
    SAND(3, '⁙'),     // Песок
    MUD(5, '~');      // Болото

    private final double price;
    private final char symbol;

    CellType(double price, char symbol) {
        this.price = price;
        this.symbol = symbol;
    }

    public double getPrice() {
        return price;
    }

    public char toChar() {
        return symbol;
    }
}
