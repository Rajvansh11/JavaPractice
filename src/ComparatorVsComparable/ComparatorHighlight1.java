package ComparatorVsComparable;

import Util.Student;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/*
the below class is used to highlight the use of
Comparator interface.This interface is used
when we can sort objects of a class on more than one field

It's also a functional interface and has the compare()
method that is used to compare two objects
 */
public class ComparatorHighlight1 {
    public static void main(String[] args) {
        //comparator to compare the students by age
        Comparator<Student>ageComparator=(s1,s2)->s1.getAge()-s2.getAge();

        //comparator to compare the students by rollNo
        Comparator<Student>rollNoComparator=(s1,s2)->s1.getRollNo()-s2.getRollNo();

        Set<Student>sortedByAge=new TreeSet<>(ageComparator);

        Set<Student>sortedByRollNo=new TreeSet<>(rollNoComparator);

        Student s1=new Student("priyank","rajvansh",21,23,"Arun Kumar");
        Student s2=new Student("aditya","kumar",12,16,"Akash Singh");
        Student s3=new Student("parth","parmar",14,18,"Manas Parmar");
        Student s4=new Student("vikram","aditya",10,12,"Pradeep Singh");

        sortedByAge.add(s1);
        sortedByAge.add(s2);
        sortedByAge.add(s3);
        sortedByAge.add(s4);

        System.out.println("Students sorted by age ...");
        for(Student s:sortedByAge)
        {
            System.out.println(s);
        }

        sortedByRollNo.add(s1);
        sortedByRollNo.add(s2);
        sortedByRollNo.add(s3);
        sortedByRollNo.add(s4);

        System.out.println("Students sorted by RollNo...");

        for(Student s:sortedByRollNo)
        {
            System.out.println(s);
        }
    }
}
