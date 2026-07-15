package encap;

    public class TeamMember {
        public String name;
        public int roll;
        private int salary;

        public TeamMember(String name, int roll, int salary) {
            this.name = name;
            this.roll = roll;
            this.salary = salary;
        }

        public int getSalary() {
            return salary;
        }
    }

}
