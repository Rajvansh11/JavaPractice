package EqualsAndHashcode;

import Util.Student;

import java.util.HashSet;
import java.util.Set;

/**
 * This class explains the relationship between the `hashCode()` and `equals()` methods in Java,
 * especially in the context of how a HashSet works.
 * <p>
 * ------------------------------------------------------------------------------
 * 🔍 Understanding hashCode() and equals()
 * ------------------------------------------------------------------------------
 * - Both `hashCode()` and `equals()` methods are defined in the Object class,
 * which is the parent class of all Java classes. That means every Java object
 * inherits these methods by default.
 * <p>
 * - If you do NOT override the `equals()` method in your own class, the default
 * behavior from Object is used, which simply compares the memory locations of
 * two objects using the `==` operator (reference equality).
 * <p>
 * ------------------------------------------------------------------------------
 * 🧠 How HashSet uses hashCode() and equals()
 * ------------------------------------------------------------------------------
 * A HashSet stores **unique elements** and ensures that no duplicates are added.
 * Internally, it uses a HashMap to achieve this uniqueness. Here's how it works:
 *
 * 1. When you add an element to a HashSet, it calls the `hashCode()` method on
 *    that element to determine the *bucket* where the value should go.
 *
 * 2. Each bucket can store multiple elements if there's a "hash collision" (when
 *    two elements have the same hash code).
 *
 * 3. To check if an element already exists in the set (and avoid duplicates),
 *    the `equals()` method is used to compare the new element with those already
 *    present in the target bucket.
 *
 * 4. If `equals()` returns `true` for any element in the bucket, the new element
 *    is considered a duplicate and is not added to the set.
 *
 * ------------------------------------------------------------------------------

 * 🪣 Buckets and Collisions
 * ------------------------------------------------------------------------------
 * - Internally, each bucket is like a small data structure — often a linked list
 * (or a tree if there are too many entries in one bucket, starting from Java 8).
 * <p>
 * - If two objects have the same hash code and fall into the same bucket, the HashMap
 * will use the `equals()` method to decide whether they are actually the same objects.
 * <p>
 * - If `equals()` returns false, the new object is added to the bucket.
 * If it returns true, the value is updated.
 * <p>
 * ------------------------------------------------------------------------------
 * 💡 Summary
 * ------------------------------------------------------------------------------
 * - `hashCode()` → Determines the bucket (fast access)
 * - `equals()`   → Confirms the exact object (avoids confusion in collisions)
 * <p>
 * Properly overriding both `hashCode()` and `equals()` is essential if you're
 * going to use your custom class as a key in a HashSet,HashMap or any hash-based collection.
 * Also remember that if two objects have the same hashcode(means that they are in the same bucket) then they may or may not
 * be equal but if they are equal then they must have the same hashcode !!
 */
public class HashCodeAndEqualsInAHashSet {

    public static void main(String[] args) {
        Student s1 = new Student("priyank", "rajvansh", 11, 21, "Arun Kumar");
        Student s2 = new Student("vikram", "aditya", 11, 21, "Arun Kumar");
        Student s3 = new Student("vikram", "singh", 22, 16, "Arun Kumar");
        Student s4 = new Student("prateek", "kumar", 23, 15, "Aayush Singh");
        Student s5 = new Student("aditya", "pandey", 15, 23, "Aayush Kulkarni");
        Student s6 = new Student("aditya", "pandey", 12, 27, "Aayush Kulkarni");
        /*
        Student s5 and s6 would be equal,but they dont have the same hashcode
        Student s1 and s2 have the same hashcode but they are not equal
         */
        Set<Student> set = new HashSet<>();
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);
        set.add(s5);
        set.add(s6);
        System.out.println();
        for (Student s : set) {
            System.out.println("current student -> " + s);
        }
    /*
    here we can notice that all the 6 objects added above are present in the set.
    if we check the logs we can see that for s1 and s2 the hashcode was called and since their hash was the same,
    the equals method was called to check for their equality.They are not equal since s1 and s2 dont have same firstName and lastName
    and hence both were added to the set !

    in the case of s5 and s6,s5.equals(s6) would evaluate to true,but their hashcode is not the same
    so equals was never called!

    This tells us that first the hashcode method is called to get the hashcode of the object and
    if the hashcode is the same then the equals method is called to check if the two objects are equal or not.
    If the two objects are equal then the second object is not added to the set.If its not equal to
    any other object in the 'bucket' then the object is added to the 'bucket' !

     */
        System.out.println("are s5 and s6 equals  ? "+s5.equals(s6));
    }
}