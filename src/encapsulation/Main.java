package encapsulation;

public class Main {
    public static void main (String[]args){
        Students student = new Students("ram","abc",20);
        System.out.println( student.name);
        System.out.println( student.schoolName);
        System.out.println(student.getMarks());
      student.name="Roy";
      student.schoolName="xyz school";
        System.out.println(student.name);
        System.out.println(student.schoolName);
        student.setMarks(25);
        System.out.println(student.getMarks());
    }
}
