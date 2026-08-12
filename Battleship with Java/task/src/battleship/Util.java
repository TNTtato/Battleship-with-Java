package battleship;

public class Util {

    public static String SHIP_PLACEMENT_PROMPT = "Enter the coordinates of the %s (%d cells):";
    public static String PROXIMITY_ERROR_MESSAGE = "Error! You placed it too close to another one. Try again:";
    public static String BAD_LOCATION_ERROR_MESSAGE = "Error! Wrong ship location! Try again:";
    public static String BAD_SHIP_SIZE_ERROR_MESSAGE = "Error! Wrong length of the %s! Try again:";


    public static int[] extractPoints(String p) {
        int[] result = new int[2];
        char[] chars = p.toCharArray();
        result[0] = chars[0] - 'A';
        int y = 0;
        for (int i = 1; i < chars.length; i++) {
            y = y * 10  + (chars[i] - '0');
        }
        result[1] = --y;

        return result;
    }

    public static boolean isBadPlacement(int[] p1, int[] p2) {
        return p1[0] != p2[0] && p1[1] != p2[1] || !checkBoundaries(p1, p2);
    }

    private static boolean checkBoundaries(int[] p1, int[] p2) {
        int x1 = p1[0];
        int x2 = p2[0];
        int y1 = p1[1];
        int y2 = p2[1];

        boolean xInBoundaries = x1 >= 0 && x1 <= 9 &&
                x2 >= 0 && x2 <= 9;
        boolean yInBoundaries = y1 >= 0 && y1 <= 9 && y2 >= 0  && y2 <= 9;

        return xInBoundaries && yInBoundaries;
    }

    public static int calcLength(int[] p1, int[] p2) {
        int deltaX = Math.abs(p1[0] - p2[0]);
        int deltaY = Math.abs(p1[1] - p2[1]);
        return deltaX == 0 ? deltaY + 1 : deltaX + 1;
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
}
