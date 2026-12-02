class Student
{
    int display()
    {
        int num1 = 4;
        int num2 = 7;
        int result = num1 + num2;
        return result;
    }
}

public class classes
{
    public static void main(String[] args)
    {
        //s1 is Object reference variable
        Student s1 = new Student();

        int ans = s1.display();
        s1.display();
        System.out.println(ans);
    }
}
