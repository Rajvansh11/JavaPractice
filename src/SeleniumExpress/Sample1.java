package SeleniumExpress;

class Home<T>
{
    T animal1;
    T animal2;

    public Home(T animal1, T animal2) {
        this.animal1 = animal1;
        this.animal2 = animal2;
    }

    public T getAnimal1() {
        return animal1;
    }

    public void setAnimal1(T animal1) {
        this.animal1 = animal1;
    }

}
public class Sample1
{
    public static void main(String[] args)
    {
        Home<Dog>dogHome=new Home<>(new Dog(),new Dog());
        Home<Cat>catHome=new Home<>(new Cat(),new Cat());


    }
}
