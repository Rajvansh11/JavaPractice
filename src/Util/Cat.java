package Util;
public class Cat extends Animal {
    String catOwnerName;

    public Cat(String catName,  String catOwnerName) {
        super(catName, "meow");
        this.catOwnerName = catOwnerName;
    }

    public Cat() {
    }

    @Override
    public String toString() {
        return "Cat{" +
                "ownerName='" + catOwnerName + '\'' +
                ", name='" + name + '\'' +
                ", sound='" + sound + '\'' +
                '}';
    }
}