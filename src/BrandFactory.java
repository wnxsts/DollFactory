public  interface BrandFactory {//abstract factory.
    Doll createDoll();
    Accessory createAccessory();
}
class BarbieFactory implements BrandFactory {
    @Override
    public Doll createDoll() {
        return new BarbieDoll();
    }
    @Override
    public Accessory createAccessory() {
        return new BarbieAccessory();
    }
}
class MonsterHighFactory implements BrandFactory{
    @Override
    public Doll createDoll() {
        return new MonsterHighDoll();
    }
    @Override
    public Accessory createAccessory() {
        return new MonsterHighAccessory();
    }
}
