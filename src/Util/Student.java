package Util;

import java.util.Objects;

public class Student
//        implements Comparable
{
    String firstName;
    String lastName;
    int rollNo;
    int age;
    String guardianName;
    /*
    So in this example the way we have defined the hashcode is by taking hash of rollNo and age.
    Also two student objects are said to be equal if their firstName,lastName and guardianNAme is same !!
     */

    public Student(String firstName, String lastName, int rollNo, int age, String guardianName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.rollNo = rollNo;
        this.age = age;
        this.guardianName = guardianName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", rollNo=" + rollNo +
                ", age=" + age +
                ", guardianName='" + guardianName + '\'' +
                '}';
    }

    public Student() {
    }

    @Override
    public int hashCode() {
        int hashcode= Objects.hash(age, rollNo);
        System.out.println("current hashcode - >"+hashcode);
        return hashcode;
    }

    @Override
    public boolean equals(Object obj) {
        System.out.println("Student class equals method called...");
        if (obj instanceof Student s) {
            return s.firstName.equals(this.firstName) && s.lastName.equals(this.lastName) && this.guardianName.equals(s.guardianName);
        }
        return false;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }
}