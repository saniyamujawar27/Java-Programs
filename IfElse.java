public class IfElse {
    public static void main(String args[])
    {
        int marks = 110;
        if(marks>80 && marks<=100)
            System.out.println("Pass. Grade 'A' ");
        else if(marks>40 && marks<80)
            System.out.println("Pass. Grade 'B' ");
        else if(marks>=0 && marks<=40)
            System.out.println("Fail");
        else
            System.out.println("Invalid");
    }
}
