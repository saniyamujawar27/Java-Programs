class person{
    String name = "Saniya";
    int age = 20;

    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }

    public person()
    {
        System.out.println("Default");
        System.out.println(0);
    }
}
public class Constructor {
    public static void main(String[] args) {
        
        person p1 = new person();
        //p1.getName();
        System.out.println(p1.getName());
        //p1.getAge();
        System.out.println(p1.getAge());
    }
}
