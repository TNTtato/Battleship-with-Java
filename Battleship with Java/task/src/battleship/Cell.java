package battleship;

public class Cell {

    private static final String HIT_SYMBOL = "X";
    private static final String MISS_SYMBOL = "M";
    private static final String SHIP_SYMBOL = "O";
    private static final String WATER_SYMBOL = "~";

    private int x;
    private int y;
    private Ship ship;
    private boolean hasShot;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.hasShot = false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Ship getShip() {
        return ship;
    }

    public void setHasShot() {
        this.hasShot = true;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public boolean hasShot() {
        return hasShot;
    }

    public String getRepresentation(boolean isFogActive) {
        String current = toString();
        if (isFogActive && SHIP_SYMBOL.equals(current)) {
            return WATER_SYMBOL;
        }

        return current;
    }

    @Override
    public String toString() {
        if (hasShot)
            return ship != null ? HIT_SYMBOL : MISS_SYMBOL;

        return ship != null ? SHIP_SYMBOL : WATER_SYMBOL;
    }
}
