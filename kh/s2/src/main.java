public class main{
    public static void main(String[] args){
        students s1 = new students(1, "Sabina", 85);
        students s2 = new students(2, "Asanali", 95);
        students s3 = new students(3, "Nurali", 99);

        System.out.println(s1.getID() + s1.getName()+ s1.setGrade());
        System.out.println(s2.getID() + s2.getName()+ s2.setGrade());


    }
}