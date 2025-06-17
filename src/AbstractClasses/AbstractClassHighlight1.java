package AbstractClasses;

abstract class Calculate {

    int v = 8;//the abstract class variable v has default visibility(package-private) and is non-static(instance dependant)

    Calculate() {
        System.out.println("abstract class constructor");
        System.out.println(v);
    }

    public int add(int a, int b) {
        return 2 * a;
    }

    public abstract int subtract(int a, int b);

    public abstract int multiply(int a, int b);

    public abstract int modulo(int a, int b);

//    public static int printToConsole(int a);//static methods cannot be overridden and hence must not be declared abstract! we can only use method hiding in the case of static methods

    public static double divide(int a,int b){return a/b;}//this is allowed...a method with the same name and signature as this method can be defined in an implementing class.This is called as method hiding!It's observed only in the case of static methods !!
}

public class AbstractClassHighlight1 extends Calculate {
    int v = 10;

    AbstractClassHighlight1() {
        System.out.println("implementation class AbstractClasses.AbstractClasseHighlight1 constructor");
    }

    @Override
    public int add(int a, int b) {
        System.out.println(v);
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return a - b;
    }

    @Override
    public int multiply(int a, int b) {
        return a * b;
    }

    @Override
    public int modulo(int a, int b) {
        return a % b;
    }

    public static void main(String[] args) {
        AbstractClassHighlight1 obj = new AbstractClassHighlight1();
        Calculate calculate=new AbstractClassHighlight1();
        System.out.println("v in calculate is -> "+calculate.v+" it's value incremented by 1 is -> "+calculate.v++);
        System.out.println("v in AbstractClasseHighlight1 is -> "+obj.v);
        //lines 58 and 59 are proof that abstract class variables are instance dependent and not final unlike interface variables !!
        obj.add(5, 6);
    }
}