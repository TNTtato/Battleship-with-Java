package battleship;

public class Field {
    private Cell[][] grid;

    public Field() {
        grid = new Cell[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                grid[i][j] = new Cell(i, j);
            }
        }
    }

    public void draw() {
        System.out.println("  1 2 3 4 5 6 7 8 9 10");
        char rowIndicator = 'A';
        for (Cell[] row : grid) {
            System.out.printf("%c", rowIndicator++);
            for (Cell cell : row) {
                System.out.print(" " + cell);
            }
            System.out.println();
        }
    }

    public boolean isTooClose(int[][] parts) {
        for (int[] part : parts) {
            int leftIdx = part[1] > 0  ? part[1] - 1 : 0;
            int rightIdx = part[1] < 9 ? part[1] + 1 : 9;
            int topIdx = part[0] > 0  ? part[0] - 1 : 0;
            int bottomIdx = part[0] < 9 ? part[0] + 1 : 9;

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

    public void placeShip(Ship ship, int[][] parts) {
        for (int[] part : parts) {
            Cell cell = grid[part[0]][part[1]];
            cell.setShip(ship);
        }
    }
}
