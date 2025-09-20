public interface Doll {
    int price();
    String name();
}

class BarbieDoll implements Doll {
    @Override
    public String name() {
        return "Barbie — pink glam";
    }

    @Override
    public int price() {
        return 25000;
    }
}

class MonsterHighDoll implements Doll {
    @Override
    public String name() {
        return "Monster High — gothic";
    }

    @Override
    public int price() {
        return 40000;
    }
}
