public final class DollFactory{
    public enum Type { BARBIE, MONSTER_HIGH }
    public Doll create(Type type){
        switch(type){
            case BARBIE:
                return  new BarbieDoll();

            case MONSTER_HIGH:
                return  new MonsterHighDoll();

            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}