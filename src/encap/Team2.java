package encap;

import java.util.ArrayList;

    public class Team2 {
        ArrayList<modifier.TeamMember> members= new ArrayList<>();
        public String teamName;
        private int totalBudget;

        public Team2(String teamName){
            this.teamName=teamName;

        }


        public void addMember(modifier.TeamMember t ){
            members.add(t);
        }
        public int getTotalBudget(){
            int total=0;
            for (TeamMember t:members)
                total=total+ t.getSalary();
            return total;
        }
    }


}
