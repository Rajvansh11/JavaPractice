package Generic;

public class BinaryOperation<T extends Number> {
    public void sum(BinaryOperation<T>obj)
    {
        System.out.println();
    }

    public static void main(String[] args) {
        BinaryOperation<Integer>o1=new BinaryOperation<>();
        BinaryOperation<Double>o2=new BinaryOperation<>();
        /*
        The below line throws an error because when o1 was initialized then T was
        instantiated as Integer and when o2 was initialized then o2 was
        initialized as Double..and when we do o1.sum(o2) then the compiler
        isn't able to resolve which value of T to use and hence we get a compilation error!!

         We can remove this error by tweaking the function parameter by introducing a wildcard as below:
         public void sum(BinaryOperation<? extends Number>obj)

         Now if we change the function definition to what's shown above by introducing a wildcard,we wouldn't get any
         error because the input parameter of the function is not dependent on the class type 'T' anymore !!

                  */
//        o1.sum(o2);
    }
}