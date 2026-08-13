package battleship;

public class Cell {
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

    @Override
    public String toString() {
        if (hasShot)
            return ship != null ? "X" : "M";

        return ship != null ? "O" : "~";
    }
}
