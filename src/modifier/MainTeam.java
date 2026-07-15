package modifier;

public class MainTeam {
    public static void main (String []args){
        Team2 team = new Team2("Teachers");

        team.teamName = "Development Team";

        TeamMember t1 = new TeamMember("Rahul", 1, 50000);
        TeamMember t2 = new TeamMember("Priya", 2, 60000);
        TeamMember t3 = new TeamMember("Aman", 3, 70000);

        team.addMember(t1);
        team.addMember(t2);
        team.addMember(t3);

        System.out.println("Team Name: " + team.teamName);
        System.out.println("Total Budget: " + team.getTotalBudget());
    }
}
