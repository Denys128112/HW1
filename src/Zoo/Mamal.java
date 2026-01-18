package Zoo;

public class Mamal extends Animal{
    private boolean hasFur;

    public Mamal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    public boolean isHasFur() {
        return hasFur;
    }

    @Override
    public String toString() {
        return super.toString()+" Mamal" +
                " hasFur:" + hasFur;
    }

}
