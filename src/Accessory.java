public interface Accessory {
    String name();
    void use();
}
class BarbieAccessory implements Accessory {
    @Override
    public String name() {
        return "pink accessories";
    }

    @Override
    public void use() {
        System.out.println("using Barbie accessories...");
    }
}

class MonsterHighAccessory implements Accessory {
    @Override
    public String name() {
        return "black accessories";
    }

    @Override
    public void use() {
        System.out.println("using Monster High accessories...");
    }
}