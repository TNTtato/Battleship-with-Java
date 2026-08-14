package battleship;

import java.util.Scanner;

import static battleship.Util.*;

public class Game {

    private static final String PLAYER_1 = "Player 1";
    private static final String PLAYER_2 = "Player 2";

    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner sc = new Scanner(System.in);


    public Game() {
        player1 = new Player(PLAYER_1, Field.create10by10(), ShipKind.values().length);
        player2 = new Player(PLAYER_2, Field.create10by10(), ShipKind.values().length);

        player1.setTargetField(player2.getOwnField());
        player2.setTargetField(player1.getOwnField());
        currentPlayer = player1;
    }

    public void start() {
        currentPlayerShipEntry();
        currentPlayerShipEntry();
        startShooting();
        sc.close();
    }



    private void currentPlayerShipEntry() {
        System.out.println(String.format(PLACE_SHIPS_INSTRUCTION, currentPlayer.getName()));
        currentPlayer.getOwnField().draw();
        enterShips();
        enterPassTurn();
        switchPlayer();
    }

    private void displayPassTurn() {
        System.out.print(PASS_TURN_PROMPT);
    }

    private void switchPlayer() {
        currentPlayer = currentPlayer == player1 ? player2 : player1;
    }

    private void startShooting() {
        System.out.println();
        while (currentPlayer.getRemainingShips() > 0) {
            drawBattlefield();
            Field enemyField = currentPlayer.getTargetField();
            System.out.println(String.format(TURN_MESSAGE_PROMPT, currentPlayer.getName()));
            int[] shot = extractPoints(sc.nextLine());
            System.out.println();
            while (enemyField.isBadShot(shot)) {
                System.out.println(BAD_SHOT_COORDINATES_ERROR_MESSAGE);
                System.out.println();
                shot = extractPoints(sc.nextLine());
            }

            ShootingStatus hit = enemyField.placeShot(shot);
            switchPlayer();
            System.out.println();
            processShootingResult(hit);
            System.out.println();
        }
    }

    public void drawBattlefield() {
        currentPlayer.getTargetField().drawWithFog();
        currentPlayer.getTargetField().drawDivisoryLine();
        currentPlayer.getOwnField().draw();
        System.out.println();
    }

    private void enterPassTurn() {
        displayPassTurn();
        sc.nextLine();
        System.out.println("...");
    }

    private void processShootingResult(ShootingStatus status) {
        switch (status) {
            case HIT:
                System.out.println(SHOOTER_HIT_MESSAGE);
                enterPassTurn();
                break;
            case MISS:
                System.out.println(SHOOTER_MISSED_MESSAGE);
                enterPassTurn();
                break;
            case SUNK:
                currentPlayer.decShips();
                if (currentPlayer.getRemainingShips() > 0) {
                    System.out.println(SHIP_SUNKEN_MESSAGE);
                    enterPassTurn();
                }  else {
                    System.out.println(LAST_SHIP_SUNKEN_MESSAGE);
                }
                break;
        }
    }

    private void enterShips() {
        for (ShipKind kind : ShipKind.values()) {
            Ship ship = ShipKind.getShip(kind);
            System.out.println(String.format(SHIP_PLACEMENT_PROMPT, ship.getName(), ship.getSize()));
            for(boolean inLoop = true; inLoop;) {
                String[] vector = sc.nextLine().split(" ");
                int[] p1 = extractPoints(vector[0]);
                int[] p2 = extractPoints(vector[1]);
                if (currentPlayer.getOwnField().isBadPlacement(p1, p2)) {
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
        Field playerField = currentPlayer.getOwnField();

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

enum ShipKind {

    AIRCRAFT, BATTLESHIP, SUBMARINE, CRUISER, DESTROYER;

    public static Ship getShip(ShipKind kind) {
        return switch (kind) {
            case AIRCRAFT -> new AircraftCarrier();
            case BATTLESHIP -> new Battleship();
            case SUBMARINE -> new Submarine();
            case CRUISER -> new Cruiser();
            case DESTROYER -> new Destroyer();
        };
    }
}
