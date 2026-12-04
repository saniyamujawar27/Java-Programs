import java.util.Scanner;

class person{
    public String name;
    public int age;

    public void getData(Scanner sc){
        System.out.println("Enter your name :");
        name = sc.nextLine();

        System.out.println("Enter your age :");
        age = sc.nextInt();
        sc.nextLine();
    }
}

class student extends person{
    public int rollno;
    public String department;

    public void getStudentData(Scanner sc){
        System.out.println("Enter your Department :");
        department = sc.nextLine();

        System.out.println("Enter your Roll No :");
        rollno = sc.nextInt();
        sc.nextLine();
    }    
}

class sports extends student{
    public String sport;
    public int marks;

    public void getSportData(Scanner sc){
        System.out.println("Enter your Sport :");
        sport = sc.nextLine();

        System.out.println("Enter your Sports marks :");
        marks = sc.nextInt();
        sc.nextLine();
    }    

    public void displayData(){
        System.out.println("-------Student Details-------");
        System.out.println("Name :" + name);
        System.out.println("Age :" + age);
        System.out.println("Department :" + department);
        System.out.println("Roll no :" + rollno);
        
        System.out.println("-------Sports Details-------");
        System.out.println("Name :" + name);
        System.out.println("Age :" + age);
        System.out.println("Sport :" + sport);
        System.out.println("Sports marks :" + marks);
    }    
}
public class InheritanceMultilevel 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        sports t1 = new sports();
        t1.getData(sc);
        t1.getStudentData(sc);
        t1.getSportData(sc);
        t1.displayData();
    }
    
}
