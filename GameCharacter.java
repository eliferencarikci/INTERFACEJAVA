public class GameCharacter implements Damageable,Upgradeable {
    String name;
    int health;
    int level;

    public GameCharacter(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    @Override
    public void takeDamage(int amount) {
        health -= amount;
        System.out.println("Character " + name + " took " + amount + " damage.Remaining health: " + health);
    }

    @Override
    public boolean isDestroyed() {
        if (health <= 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void upgrade() {
        level++;
        health += 20;
        System.out.println("Character " + name+ "leveled up to "+level+". Health: "+ health+ ".");


    }
}