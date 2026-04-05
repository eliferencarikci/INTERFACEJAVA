public class Weapon implements Damageable,Repairable{
 String name;
 int durability;

 public Weapon(String name,int durability){
     this.name=name;
     this.durability=durability;
 }
 @Override
    public void takeDamage(int amount){
     durability -= amount;
     System.out.println("Weapon "+ name+ "durability reduced to "+durability);
 }
    @Override
    public void  repair(int amount){
     durability += amount;
        System.out.println("Weapon "+name+ "repaired.Durability: "+durability);
    }
    @Override
    public boolean isDestroyed(){
     if (durability<=0){
         return true;
     }else {
         return false;
     }
    }
}
