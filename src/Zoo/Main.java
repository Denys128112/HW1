package Zoo;
class Animaluser{
    public static void main(String[] args) {
        Dog d1 = new Dog("Bailey", 5, true, "zwergpincher");
        Dog d2 = new Dog("Bailey", 5, true, "zwergpincher");
        Cat c1=new Cat("Murchik",4,false,"gray");
        Mamal c2=new Cat("",6,true,"orange");
        System.out.println("d1 == d2: " + (d1 == d2));
        System.out.println("d1.equals(d2): " + d1.equals(d2));

        feed(d1);
        feed(c1);
        feed(c2);
    }
    public static void feed(Animal animal){
        if (animal instanceof Dog) {
            System.out.println((Dog)animal+" sayed:'Woof'");
        }
        else if (animal instanceof Cat) {
            System.out.println((Cat)animal+" sayed: 'Meow'");
        }
    }
}
