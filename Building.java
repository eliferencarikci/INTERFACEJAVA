public class Building implements Damageable,Repairable,Upgradeable{
    String type;
    int health;
    int level;

    public Building(String type,int health,int level){
        this.type=type;
        this.health=health;
        this.level=level;
    }
    @Override
    public void takeDamage(int amount){
        health-=amount;
        System.out.println(type+" building took "+amount+" damage. Remaining health: "+health);
    }
    @Override
    public void  repair(int amount){
        health += amount;
        System.out.println(type+" building repaired. Health:"+ health);
    }
    @Override
    public void upgrade(){
        level++;
        System.out.println(type+" building repaired.Health: "+health);
    }
    @Override
    public boolean isDestroyed(){
        if (health<=0){
            return true;
        }else {
            return false;
        }
    }
}
