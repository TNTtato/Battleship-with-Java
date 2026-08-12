package battleship;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
        /*

        String[][] field = {
                {" ", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"},
                {"A", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"B", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"C", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"D", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"E", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"F", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"G", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"H", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"I", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
                {"J", "~", "~", "~", "~", "~", "~", "~", "~", "~", "~"},
        };

        for (String[] row : field) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coordinates of the ship:");
        String[] vector = sc.nextLine().split(" ");
        int[] p1 = extractPoints(vector[0]);
        int[] p2 = extractPoints(vector[1]);

        if (p1[0] != p2[0] && p1[1] != p2[1] || !checkBoundaries(p1, p2)) {
            System.out.println("Error");
        } else {
            int deltaX = Math.abs(p1[0] - p2[0]);
            int deltaY = Math.abs(p1[1] - p2[1]);
            int length = deltaX == 0 ? deltaY + 1 : deltaX + 1;
            int[][] parts = getParts(p1, p2, length);
            System.out.println("Length: " + length);
            System.out.print("Parts: ");
            for (int[] part : parts) {
                char letter = (char) ((char) (part[0] - 1) + 'A');
                System.out.printf("%c%d ", letter, part[1]);
            }
            System.out.println();
        }
    }

    public static int[] extractPoints(String p) {
        int[] result = new int[2];
        char[] chars = p.toCharArray();
        result[0] = chars[0] - 'A' + 1;
        int y = 0;
        for (int i = 1; i < chars.length; i++) {
            y = y * 10  + (chars[i] - '0');
        }
        result[1] = y;

        return result;
    }

    public static int[][] getParts(int[] p1, int[] p2, int length) {
        int[][] result = new int[length][2];
        int delta = p1[0] - p2[0] + p1[1] - p2[1];
        int inc = -1 * (delta) / Math.abs(delta);
        boolean horizontal = Math.abs(p1[0] - p2[0]) == 0;
        result[0][0] = p1[0];
        result[0][1] = p1[1];
        for (int i = 1; i < length; i++) {
            if (horizontal) {
                result[i][0] = result[0][0];
                result[i][1] = result[i - 1][1] + inc;
            } else {
                result[i][0] = result[i - 1][0] + inc;
                result[i][1] = result[0][1];
            }
        }
        return result;
    }

    public static boolean checkBoundaries(int[] p1, int[] p2) {
        //System.out.println(p1[0] + "," + p1[1] + " " +p2[0] + "," + p2[1]);
        int x1 = p1[0];
        int x2 = p2[0];
        int y1 = p1[1];
        int y2 = p2[1];

        boolean xInBoundaries = x1 >= 1 && x1 <= 10 &&
                x2 >= 1 && x2 <= 10;
        boolean yInBoundaries = y1 >= 1 && y1 <= 10 && y2 >= 1  && y2 <= 10;

        return xInBoundaries && yInBoundaries;
    }

         */
}
