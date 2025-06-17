package Util;

public class Candidates
{
    private String firstName;
    private String lastName;
    private int age;
    private String sport;

    public Candidates(){}
    public Candidates(String fn,String ln,int a,String sp)
    {
        firstName=fn;
        lastName=ln;
        age=a;
        sport=sp;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }
}
