package modifier;

public class Main {
    public static void main (String []args ){
        Profile p = new Profile("rai","dark","abcde",100000);
        System.out.println(p.username);
        System.out.println(p.theme);
        System.out.println(p.getPassword());
        System.out.println(p.getAccountBalance());
        p.username="ram";
        p.theme="light";
        p.setPassword("hhhhh");
        p.setAccountBalance(20000000);
        System.out.println(p.username +" " +p.theme+" "+ p.getPassword()+" "+p.getAccountBalance());
    }
}
