package battleship;

public class Ship {
    private String name;
    private int size;
    private int health;
    private boolean debunked = false;

    public Ship(String name, int size) {
        this.name = name;
        this.size = size;
        this.health = size;
    }

    public String getName() {
        return name;
    }
    public int getSize() {
        return size;
    }
    public int getHealth() {
        return health;
    }
    public boolean isDebunked() {
        return debunked;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            debunked = true;
        }
    }
}
