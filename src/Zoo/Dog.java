package Zoo;

import java.util.Objects;

public class Dog extends Mamal{
    private String breed;

    public Dog(String name, int age, boolean hasFur, String breed) {
        super(name, age, hasFur);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public String toString() {
        return super.toString()+" Dog" +
                "breed:'" + breed + '\'';
    }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return Objects.equals(breed, dog.breed)&& Objects.equals(dog.getName(),this.getName())&& Objects.equals(dog.getAge(),this.getAge());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getAge(),getName(),breed);
    }
}
