package Util;
public class Animal extends LivingBeings {
    String name;
    String sound;

    public Animal() {
    }

    public Animal(String nameOfAnimal, String soundOfAnimal) {
        name = nameOfAnimal;
        sound = soundOfAnimal;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", sound='" + sound + '\'' +
                '}';
    }
}