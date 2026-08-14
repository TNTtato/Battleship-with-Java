package battleship;

public class Player {

    private String name;
    private Field ownField;
    private Field targetField;
    private int remainingShips;

    public Player(String name, Field ownField, int remainingShips) {
        this.name = name;
        this.ownField = ownField;
        this.remainingShips = remainingShips;
    }

    public String getName() {
        return name;
    }

    public Field getOwnField() {
        return ownField;
    }

    public Field getTargetField() {
        return targetField;
    }

    public void setTargetField(Field targetField) {
        this.targetField = targetField;
    }

    public int getRemainingShips() {
        return remainingShips;
    }

    public void decShips() {
        remainingShips--;
    }
}
