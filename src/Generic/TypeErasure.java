package Generic;

class Test<T1,T2 extends Number>
//class Test<T1,T2>//this won't work because then both T1 and T2 are promoted to Object type at runtime and both the push methods defined in the class would then have the sa,me signature and the compiler won't know which push to call !
{
    T1 ob1;T2 ob2;
    void push(T1 obj){this.ob1=obj;
        System.out.println("ob1 -> "+obj);}
    void push(T2 obj){this.ob2=obj;
        System.out.println("ob2 -> "+this.ob2);}
}
public class TypeErasure<T1,T2 extends Number> {
    public static void main(String[] args) {
        Test<Integer,Number>n=new Test<>();
        n.push(5.5);//this works because at runtime the type of T1 is changed to Object and the type of T2 becomes Number and hence the compiler calls the second push method because it accepts a Number parameter
    }
}