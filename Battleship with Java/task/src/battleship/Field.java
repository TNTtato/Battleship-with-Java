package battleship;

import static battleship.ShootingStatus.*;

public class Field {
    private Cell[][] grid;
    private int maxX;
    private int maxY;

    public static Field create10by10() {
        return new Field(10, 10);
    }

    private Field(int maxX, int maxY) {
        this.maxX = maxX;
        this.maxY = maxY;
        grid = new Cell[this.maxX][this.maxY];
        for (int i = 0; i < this.maxX; i++) {
            for (int j = 0; j < this.maxY; j++) {
                grid[i][j] = new Cell(i, j);
            }
        }
    }

    public void draw() {
        draw(false);
    }

    public void drawWithFog() {
        draw(true);
    }

    private void draw(boolean isFogActive) {
        System.out.print(" ");
        for (int i = 1; i <= this.maxY; i++) {
            System.out.print(" " + i);
        }
        System.out.println();
        char rowIndicator = 'A';
        for (Cell[] row : grid) {
            System.out.printf("%c", rowIndicator++);
            for (Cell cell : row) {
                String cellRepresentation = cell.getRepresentation(isFogActive);
                System.out.print(" " + cellRepresentation);
            }
            System.out.println();
        }
    }

    public boolean isTooClose(int[][] parts) {
        for (int[] part : parts) {
            int leftIdx = part[1] > 0  ? part[1] - 1 : 0;
            int rightIdx = part[1] < maxY - 1 ? part[1] + 1 : maxY - 1;
            int topIdx = part[0] > 0  ? part[0] - 1 : 0;
            int bottomIdx = part[0] < maxX - 1 ? part[0] + 1 : maxX - 1;

            Cell leftCell = grid[part[0]][leftIdx];
            Cell rightCell = grid[part[0]][rightIdx];
            Cell topCell = grid[topIdx][part[1]];
            Cell bottomCell = grid[bottomIdx][part[1]];

            if (leftCell.getShip() != null
                    || rightCell.getShip() != null
                    || topCell.getShip() != null
                    || bottomCell.getShip() != null) {
                return true;
            }
        }
        return false;
    }

    public boolean isBadPlacement(int[] p1, int[] p2) {
        return p1[0] != p2[0] && p1[1] != p2[1] || !checkBoundaries(p1, p2);
    }

    public boolean isBadShot(int[] shot) {
        return !checkBoundaries(shot, new int[]{0, 0});
    }

    public ShootingStatus placeShot(int[] shot) {
        Cell cell = grid[shot[0]][shot[1]];
        if (cell.hasShot()) {
            return cell.getShip() != null ? HIT : MISS;
        }
        cell.setHasShot();
        Ship ship = cell.getShip();
        if (ship != null) {
            ship.takeDamage(1);
            return ship.isSunken() ? SUNK : HIT;
        }
        return MISS;
    }

    private boolean checkBoundaries(int[] p1, int[] p2) {
        int x1 = p1[0];
        int x2 = p2[0];
        int y1 = p1[1];
        int y2 = p2[1];

        boolean xInBoundaries = x1 >= 0 && x1 < maxX &&
                x2 >= 0 && x2 < maxX;
        boolean yInBoundaries = y1 >= 0 && y1 < maxY && y2 >= 0  && y2 < maxY;

        return xInBoundaries && yInBoundaries;
    }

    public void placeShip(Ship ship, int[][] parts) {
        for (int[] part : parts) {
            Cell cell = grid[part[0]][part[1]];
            cell.setShip(ship);
        }
    }

    public void drawDivisoryLine() {
        for (int i = 0; i <= maxX * 2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
