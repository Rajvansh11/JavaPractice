package Generic;

/*
the below class deep dives into what kind of elements can List<? super Cat> can store
and what kind of elements we can add and retrieve from it?
 */

import Util.Animal;
import Util.Cat;
import Util.Dog;
import Util.Person;

import java.util.ArrayList;
import java.util.List;
public class GenericHighlight1 {
    public static void main(String[] args) {

        ArrayList<Animal> animalList = new ArrayList<>();
        Animal animal = new Animal("wolf", "howl");
        Cat cat = new Cat("kitten","raj");
        Animal dog = new Dog("spike", "bulldog");
        animalList.add(animal);
        animalList.add(cat);
        animalList.add(dog);
        List<? super Cat> catList = animalList;
        System.out.println("animals are as follows ...");
        for (Animal a : animalList) {
            System.out.println("current animal -> " + a);
        }
        System.out.println("cats and their subclasses are as below : ");
        for (Object o : catList) {
            System.out.println("current object -> " + o + " cat instance ? -> " + (o instanceof Cat));
        }

        List<Object>objectList=new ArrayList<>();
        Object p=new Person("priyank","rajvansh");//the class person is not present in the hierarchy chain that contains the Object and the Cat class i.e, Person doesn't extend Animal and hence is not a parent of Cat in any way !
        Object a=new Animal("cow","moo");
        objectList.add(p);
        objectList.add(a);

        catList=objectList;
        for(Object o:catList)
        {
            System.out.println("current cat object -> "+o);
        }
        Cat c=new Cat();
        catList.add(c);//we can also add a cat or any of it's subtypes to catList

/*
        this helps us prove the fact that List<? super cat> just tells us that we are not sure
        what different kind of objects are present in this list..because as we saw the list
        can contain Person,Animal,Cat or even s subtype of Cat objects !!
        Also,we can only add objects of type Cat or a subtype of Cat to this list !
 */
        Animal firstAnimal = animalList.get(0);
//        Animal b=catList.get(0);//throws a compilation error coz Animal is not the highest supertype of all elements that may be present in the list !
//        Cat c=catList.get(0);//this also throws an error because Cat  need not necessarily be the supertype of all elements in the list !
        Object o = catList.get(0);//works because Object is the highest supertype of all java objects !
    }
}