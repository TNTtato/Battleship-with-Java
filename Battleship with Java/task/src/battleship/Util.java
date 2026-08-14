package battleship;

public class Util {

    public static String SHIP_PLACEMENT_PROMPT = "Enter the coordinates of the %s (%d cells):";
    public static String PROXIMITY_ERROR_MESSAGE = "Error! You placed it too close to another one. Try again:";
    public static String BAD_LOCATION_ERROR_MESSAGE = "Error! Wrong ship location! Try again:";
    public static String BAD_SHIP_SIZE_ERROR_MESSAGE = "Error! Wrong length of the %s! Try again:";
    public static String START_GAME_MESSAGE = "The game starts!";
    public static String SHOOT_PROMPT = "Take a shot!";
    public static String BAD_SHOT_COORDINATES_ERROR_MESSAGE = "Error! You entered the wrong coordinates! Try again:";
    public static String SHOOTER_HIT_MESSAGE = "You hit a ship!";
    public static String SHOOTER_MISSED_MESSAGE = "You missed!";
    public static String SHIP_SUNKEN_MESSAGE = "You sank a ship!";
    public static String LAST_SHIP_SUNKEN_MESSAGE = "You sank the last ship. You won. Congratulations!";
    public static String PLACE_SHIPS_INSTRUCTION = "%s, place your ships on the game field";
    public static String PASS_TURN_PROMPT = "Press Enter and pass the move to another player";
    public static String TURN_MESSAGE_PROMPT = "%s, it's your turn:";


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
