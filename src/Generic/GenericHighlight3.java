package Generic;

public class GenericHighlight3<T> {
    /*
    notice that we cannot declare a type variable as static because the type of the variable would depend
    on the class type T which is inferred from the object.Since it has a dependency on the object,hence it cannot be static.
    For the same reason we can also not have static method as below in GenericHighlight3 i.e, a method like

    public static void someFunction(T t)

    is not allowed.Because in order to be static it must not be dependent on any instance of the class but
    the type parameter T can be inferred only from the instance.What we can do however is define a new
    type variable for the method if we want to make it static.

    public static <T> void someFunction(T t) or
    public static <U> void someFunction(U u),if you don't want to mask the T at the class level

    Keep in mind that the T in someFunction now masks the T used in GenericHighlight3 !
     
*/

//    public static T arg;

    public  T arg;
}
