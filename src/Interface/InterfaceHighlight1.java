package Interface;

interface Calculate {
    int v=9;//Interface variables are public, static, and final. We cannot change an interface variable to be non-static or non-final. The only access modifier allowed for an interface variable is public

    /*
    interface methods can only be private or public,not package-private(default) or protected
    protected int add(int a, int b) throws a compilation error since protected methods are not allowed here !
    */

    /*
     By default, an interface method is public & abstract i.e, a method like:
        void doSomething()
     is treated as :
        public abstract void doSomething() by the compiler
     */
    static String getInfo()
    {
        return "this is an example of an static  interface method";
    }

}

public class InterfaceHighlight1
{

}