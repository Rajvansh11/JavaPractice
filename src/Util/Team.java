package Util;

/**
 * The Team class is used to represent a scenario where a natural order of sorting
 * can be defined based on a single field of the class — in this case, matchesWon.
 * <p>
 * Since we want to sort teams based on matchesWon, we implement the Comparable
 * interface. This allows non-hashed data structures (like TreeSet, PriorityQueue, etc.)
 * to sort Team objects based on that attribute.
 * <p>
 * Note: Comparable defines natural ordering, not object equality.
 * To check equality (e.g., in HashSet), equals() and hashCode() should be overridden.
 *
 */
public class Team implements Comparable<Team> {
    String teamName;
    int matchesWon;

    public Team() {
    }

    public Team(String teamName, int matchesWon) {
        this.teamName = teamName;
        this.matchesWon = matchesWon;
    }

    @Override
    public int compareTo(Team o) {
        System.out.println("compareTo method of Team class called ...");
        return Integer.compare(this.matchesWon, o.matchesWon);
    }

    @Override
    public String toString() {
        return "Team{" +
                "teamName='" + teamName + '\'' +
                ", matchesWon=" + matchesWon +
                '}';
    }

    // Optional: For correct behavior in hashed collections
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Team team = (Team) obj;
        return matchesWon == team.matchesWon && teamName.equals(team.teamName);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(teamName, matchesWon);
    }
}