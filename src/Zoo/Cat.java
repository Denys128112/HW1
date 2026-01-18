package Zoo;

public class Cat extends Mamal{
    private String color;

    public Cat(String name, int age, boolean hasFur, String color) {
        super(name, age, hasFur);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return super.toString()+" Cat" +
                "color:'" + color + '\'';
    }
}
