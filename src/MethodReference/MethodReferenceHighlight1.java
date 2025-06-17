package MethodReference;

/**
 * Method Reference Types in Java:
 * <p>
 * | Type                             | Syntax                      | Use When                                   | Example               |
 * |----------------------------------|-----------------------------|--------------------------------------------|-----------------------|
 * | 1️⃣ Static method reference      | ClassName::staticMethod     | You're referring to a static method        | Math::abs             |
 * | 2️⃣ Instance method of an object | objectRef::instanceMethod   | You already have an object                 | myList::size          |
 * | 3️⃣ Instance method of a class   | ClassName::instanceMethod   | The object will be passed in automatically | String::toLowerCase   |
 * | 4️⃣ Constructor reference        | ClassName::new              | You want to create new objects             | ArrayList::new        |
 * <p>
 * Notes:
 * - Method references are a shorthand for lambda expressions.
 * - They must match the functional interface's method signature.
 * - For type 3 (ClassName::instanceMethod), the first parameter becomes the calling object.Hence, the first object must be the object parameter we would use to call the referencing function
 */

public class MethodReferenceHighlight1 {
    public static void main(String[] args) {
        FirstInterface fi1 = Greet::sayHello;//Type1
        fi1.f1();
        FirstInterface fi2 = new Greet()::sayHeyy;//Type2
        fi2.f1();
        SecondInterface si1 = Greet::sayHeyy;//Type3
        si1.f2(new Greet());//the first parameter is the calling object,if we had more parameters here it would be supplied as input to the interface function!
        ThirdInterface ti1=Greet::sayNamaste;
        ti1.f3(new Greet(),"Priyank");//Type 3 ,but this accepts one more string argument,just to show how type3 works !!
    }
}

class Greet
{

    public static void sayHello()
    {
        System.out.println("Hello, I am the static function sayHello() of class Greet");
    }

    public void sayHeyy()
    {
        System.out.println("Hey, I am the non-static function sayHeyy() inside class Greet");
    }

    public void sayNamaste(String name) {
        System.out.println("Namaste "+ name+" I am the non static method of class Greet and I accept 1 String argument");
    }
}

interface FirstInterface {
    public void f1();
}

interface SecondInterface {
    public void f2(Greet obj);
}
interface ThirdInterface
{
    public void f3(Greet obj,String s);
}