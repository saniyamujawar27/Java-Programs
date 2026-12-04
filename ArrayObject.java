class Student{
    int marks;
    String name;
    int rollno;
}
public class ArrayObject{
    public static void main(String[] args) {
        
        Student s1 = new Student();
        s1.name = "Saniya";
        s1.rollno = 2029;
        s1.marks = 89;

        Student s2 = new Student();
        s2.name = "Sabiya";
        s2.rollno = 2025;
        s2.marks = 90;

        Student s3 = new Student();
        s3.name = "John";
        s3.rollno = 2089;
        s3.marks = 56;

        Student student[] = new Student[3];
        student[0] = s1;
        student[1] = s2;
        student[2] = s3;

        for(int i=0; i<student.length; i++)
        {
            System.out.println("Name :" + student[i].name);
            System.out.println("Roll no :" + student[i].rollno);
            System.out.println("Marks :" + student[i].marks);
        }
    }
}