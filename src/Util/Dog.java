package Util;
public class Dog extends Animal {
    String breed;

    public Dog() {
    }

    public Dog(String nameOfDog, String breedOfDog) {
        super(nameOfDog, "bark");
        breed = breedOfDog;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "breed='" + breed + '\'' +
                ", name='" + name + '\'' +
                ", sound='" + sound + '\'' +
                '}';
    }
}