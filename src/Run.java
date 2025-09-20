public class Run {

    public void demoAll() {
        System.out.println("=== Barbie & Monster High Factory Demo ===");

        DollFactory factory = new DollFactory();
        Doll barbie = factory.create(DollFactory.Type.BARBIE);
        Doll monster = factory.create(DollFactory.Type.MONSTER_HIGH);

        BrandFactory barbieFactory = new BarbieFactory();
        Accessory barbieAccessory = barbieFactory.createAccessory();

        BrandFactory monsterFactory = new MonsterHighFactory();
        Accessory monsterAccessory = monsterFactory.createAccessory();

        System.out.println("Barbie set: " + barbie.name() + " costs " + barbie.price() +
                " with " + barbieAccessory.name());

        System.out.println("Monster High set: " + monster.name() + " costs " + monster.price() +
                " with " + monsterAccessory.name());
    }

    public void run() {
        demoAll();
    }
}