package encap;

import modifier.Team2;
import modifier.TeamMember;

public class Main {
    public static void main (String []args){
        modifier.Team2 team = new Team2("Teachers");

        team.teamName = "Development Team";

        modifier.TeamMember t1 = new modifier.TeamMember("Rahul", 1, 50000);
        modifier.TeamMember t2 = new modifier.TeamMember("Priya", 2, 60000);
        modifier.TeamMember t3 = new TeamMember("Aman", 3, 70000);

        team.addMember(t1);
        team.addMember(t2);
        team.addMember(t3);

        System.out.println("Team Name: " + team.teamName);
        System.out.println("Total Budget: " + team.getTotalBudget());
    }
}

}
