public class GameMain {
    public static void main(String[] args) {


     GameManager manager = new GameManager();


        GameCharacter gc = new GameCharacter("Elif",10,90);
        Weapon wp = new Weapon("Excalibur",98);
        Building bg = new Building("Stone Wall",25,98);

        manager.applyDamage(gc,20);
        manager.applyDamage(wp,78);
        manager.applyDamage(bg,67);

        manager.repairObject(wp,45);
        manager.repairObject(bg,69);

        manager.upgradeObject(bg);
        manager.upgradeObject(gc);

        System.out.println(gc.name +"is destroyed?"+ gc.isDestroyed());
        System.out.println(bg.type+"is destroyed?"+bg.isDestroyed());
        System.out.println(wp.name+"is destroyed?"+wp.isDestroyed());












    }
}
