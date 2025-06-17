package Stream;

import Util.*;

import java.util.ArrayList;
import java.util.List;

public class CollectorsHighlight {



    
    public static List<Student> getStudentList()
    {
        Student s1=new Student("priyank","rajvansh",11,21,"Arun Kumar");
        Student s2=new Student("parth","parmar",12,23,"Manas Parmar");
        Student s3=new Student("sourav","jha",9,17,"Anil Jha");
        Student s4=new Student("vivek","raghuvanshi",15,19,"Prakash Raghuvanshi");
        Student s5=new Student("swastik","singh",21,20,"Arvind Singh");
        Student s6=new Student("ranveer","singh",24,22,"Babhru Singh");
        Student s7=new Student("kaliket","kumar",28,25,"Sandeep Rathod");

        List<Student>studentList=new ArrayList<>();
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);
        studentList.add(s6);
        studentList.add(s7);

        return studentList;
    }

    public static List<Animal> getAnimalList(){
        Animal a1=new Animal("wolf","howl");
        Animal a2=new Animal("snake","hiss");
        Animal a3=new Animal("bird","chirp");
        Animal a4=new Dog("spike","bulldog");
        Animal a5=new Dog("gunpowder","great dane");
        Animal a6=new Cat("kitten","raj");
        Animal a7=new Cat("snowy","vansh");

        List<Animal>animalList=new ArrayList<>();
        animalList.add(a1);
        animalList.add(a2);
        animalList.add(a3);
        animalList.add(a4);
        animalList.add(a5);
        animalList.add(a6);
        animalList.add(a7);

        return animalList;
    }

    public static List<Person> getPersonList() {
    Person p1=new Person("Priyank","Rajvansh");
    Person p2=new Person("Vikram","Sarabhai");
    Person p3=new Person("Kailash","Kher");
    Person p4=new Person("Amitabh","Bacchan");
    Person p5=new Person("Anup","Kumar");
    Person p6=new Person("Arun","Kumar");
    Person p7=new Person("Shivam","Singh");

    List<Person>personList=new ArrayList<>();
    personList.add(p1);
    personList.add(p2);
    personList.add(p3);
    personList.add(p4);
    personList.add(p5);
    personList.add(p6);
    personList.add(p7);

    return personList;
    }
}