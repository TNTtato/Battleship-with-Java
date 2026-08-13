package battleship;

import java.util.Scanner;

import static battleship.Util.*;

public class Game {

    private Field playerField;
    private int remainingShips;
    private Scanner sc = new Scanner(System.in);
    private Ship[] ships = {
            new AircraftCarrier(),
            new Battleship(),
            new Submarine(),
            new Cruiser(),
            new Destroyer(),
    };

    public Game() {
        playerField = Field.create10by10();
        remainingShips = ships.length;
    }

    public void start() {
        playerField.draw();
        enterShips();
        startShooting();
        sc.close();
    }

    private void startShooting() {
        System.out.println();
        System.out.println(START_GAME_MESSAGE);
        System.out.println();
        playerField.drawWithFog();
        System.out.println();
        System.out.println(SHOOT_PROMPT);
        System.out.println();
        while (remainingShips > 0) {
            int[] shot = extractPoints(sc.nextLine());
            System.out.println();
            while (playerField.isBadShot(shot)) {
                System.out.println(BAD_SHOT_COORDINATES_ERROR_MESSAGE);
                System.out.println();
                shot = extractPoints(sc.nextLine());
            }

            ShootingStatus hit = playerField.placeShot(shot);
            playerField.drawWithFog();
            System.out.println();
            processShootingResult(hit);
            System.out.println();
        }
    }

    private void processShootingResult(ShootingStatus status) {
        switch (status) {
            case HIT:
                System.out.println(SHOOTER_HIT_MESSAGE);
                break;
            case MISS:
                System.out.println(SHOOTER_MISSED_MESSAGE);
                break;
            case SUNK:
                remainingShips--;
                System.out.println(remainingShips > 0 ? SHIP_SUNKEN_MESSAGE : LAST_SHIP_SUNKEN_MESSAGE);
                break;
        }
    }

    private void enterShips() {
        for (Ship ship : ships) {
            System.out.println(String.format(SHIP_PLACEMENT_PROMPT, ship.getName(), ship.getSize()));
            for(boolean inLoop = true; inLoop;) {
                String[] vector = sc.nextLine().split(" ");
                int[] p1 = extractPoints(vector[0]);
                int[] p2 = extractPoints(vector[1]);
                if (playerField.isBadPlacement(p1, p2)) {
                    System.out.println(BAD_LOCATION_ERROR_MESSAGE);
                } else if (calcLength(p1, p2) != ship.getSize()) {
                    System.out.println(String.format(BAD_SHIP_SIZE_ERROR_MESSAGE, ship.getName()));
                } else {
                    inLoop = placedOrRetry(ship, p1, p2);
                }
            }
        }
    }

    private boolean placedOrRetry(Ship ship, int[] p1, int[] p2) {
        final boolean RETRY = true;
        final boolean PLACED = !RETRY;

        int[][] parts = getParts(p1, p2, ship.getSize());

        if (playerField.isTooClose(parts)) {
            System.out.println(PROXIMITY_ERROR_MESSAGE);
            return RETRY;
        }

        try {
            playerField.placeShip(ship, parts);
            playerField.draw();
            return PLACED;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return RETRY;
        }
    }
}
