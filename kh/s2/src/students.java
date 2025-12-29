public class students{
    private int ID;
    private String name;
    private double grade;
    public students (int ID, String name,double grade){
        this.ID=ID;
        this.name=name;
        this.grade=grade;
    }

    public int getID() {
        return ID;
    }
    public String getName() {
        return name;
    }
    public double setGrade(){
        if (grade>0 && grade<100);
        return grade;
    }

    public void getGrade(double grade) {
        this.grade=grade;
    }
    public void setID(int ID){
        this.ID=ID;
    }
    public void setName(String name){
        this.name=name;
    }
}