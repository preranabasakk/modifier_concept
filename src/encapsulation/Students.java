package encapsulation;

public class Students {
    public String name;
    public String schoolName;
    private int marks;

    public Students(String name,String schoolName,int marks){
        this.name=name;
        this.schoolName=schoolName;
        this.marks=marks;
    }

    public int getMarks(){
        return marks;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }

}
