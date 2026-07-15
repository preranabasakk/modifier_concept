package modifier;

    public class Profile {
        public String username;
        public String theme;
        private String password;
        private int accountBalance;

        public Profile(String  username, String theme,String password,int accountBalance){
            this.username=username;
            this.theme=theme;
            this.password=password;
            this.accountBalance=accountBalance;
        }

        public String getPassword() {
            return password;
        }
        public void setPassword(String password){
            this.password=password;
        }

        public int getAccountBalance() {
            return accountBalance;
        }

        public void setAccountBalance(int accountBalance) {
            this.accountBalance = accountBalance;
        }
    }



