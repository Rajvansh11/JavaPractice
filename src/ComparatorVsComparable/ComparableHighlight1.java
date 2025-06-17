package ComparatorVsComparable;

import Util.Team;

import java.util.Set;
import java.util.TreeSet;
/*
the below class highlights the use of Comparable interface
 */
public class ComparableHighlight1 {
    public static void main(String[] args) {
        Set<Team>teams=new TreeSet<>();//stores the elements in sorted order
        Team kkr=new Team("KKR",3);
        Team rr=new Team("RR",5);
        Team mi=new Team("MI",4);
        Team csk=new Team("CSK",7);//Thala for a reason :)
       teams.add(kkr);
       teams.add(rr);
       teams.add(mi);
       teams.add(csk);
        System.out.println();
        System.out.println("Teams in increasing order of matches won are ...");
       for(Team t:teams)
       {
           System.out.println(t);
       }
    }
}
