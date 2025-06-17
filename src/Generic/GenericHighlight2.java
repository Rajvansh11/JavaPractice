package Generic;

import Util.Animal;
import Util.Dog;

import java.util.ArrayList;
import java.util.List;

public class GenericHighlight2 {
    public static void main(String[] args) {
        List<? extends Animal>animalList=new ArrayList<>();
        Animal a1=new Animal("bear","bearSoundd");
        Animal a2=new Dog("spike","woof");
//        animalList.add(a1);//gives compilation error
//        animalList.add(a2);//gives compilation error
        animalList.add(null);

/*
        now if we try to do something like animalList.add(a1) or animalList.add(a2) then the compiler
        wouldn't let up do it..why because we could do something as below:

        List<Dog>dogList=new ArrayList<>();
        List<? extends Animal>animalList=dogList;
        now animalList can exclusively store only Dog objects and not objects of any other kind and
        hence the compiler doesn't let us add anything to animalList
        because we may have assigned it to a list of some specific type of Animal !
        However, we can still add null to animalList i.e animalList.add(null) works fine!!

        The declaration List<? extends Animal> is a way of telling the compiler that I am
        sure the list contains Animal objects,I am just not sure that what 'type' of Animal
        objects..it could be a Dog,or a Cat or anything of type Animal or its child type..but it will be an Animal for sure

        Also ,while retrieving elements from the list we can directly store them in
        an Animal reference as below!
        Animal a=animalList.get(0);

 */

/*
        ****PECS(Producer Extends Consumer Super)Principle****
        ------------------------------------------------------
        i)Use List<? extends T> when you need read-only access to a known type hierarchy
        ii)Use List<? super T> when you need write access to a known type hierarchy
 */
        /*
            /*

    ****tip****
    -----------
    i)<? extends T> when you're only consuming values.
    ii)<? super T> when you're only producing values.
    iii)<T> when you're doing both and want full control.

     */
    }
}