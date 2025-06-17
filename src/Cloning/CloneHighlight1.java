package Cloning;
/*
This code highlights the use of the clone() method in Java:

1. The clone() method is defined in the Object class and has protected access by default.
2. To enable cloning, a class must implement the Cloneable interface; otherwise, calling the clone() method
   will throw a CloneNotSupportedException at runtime — even if the class overrides the method.
3. The Cloneable interface is a marker interface. It does not contain any methods and serves only to indicate
   that the class supports cloning.
4. If a class implements the Cloneable interface and does not override clone(), the Object class's implementation
   is used, which performs a shallow copy.
   However, if Cloneable is not implemented, calling clone() results in a CloneNotSupportedException.

*/

import Util.Birthday;
import Util.Employee;


public class CloneHighlight1 {
    public static void main(String[] args) {
        Birthday bday=new Birthday(11,3,2001);
        Employee e1=new Employee("IT",12345678L,bday);
        System.out.println("original employee -> "+e1);
        Employee e2=(Employee)e1.clone();
        Birthday bdayNew=new Birthday(20,7,1971);
        e2.setBday(bdayNew);
        System.out.println("original employee after changing clone object bday -> "+e1);
        System.out.println("cloned object -> "+e2);
    }
}
