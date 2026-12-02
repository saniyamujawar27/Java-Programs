
class Student
{
    void display()
    {
        System.out.println("Hello Student");
        System.out.println("Welcome to Java Programming");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        //s1 is Object reference variable
        Student s1 = new Student();

        s1.display();
    }
}
