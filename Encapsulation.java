class person{

    private double balance = 400000;
    private String name = "saniya";
    private int age = 20;

    //getBalance is called as getter
    public double getBalance()
    {
        return balance; 
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
    //setName is called as setter.
    public String setName(String r)
    {
        return name = r;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        
        person p1 = new person();
        p1.getName();
        p1.getAge();
        p1.getBalance();
        p1.setName("Jonny");
        System.out.println("Name :" + p1.setName("Jonny"));
        System.out.println("Age :" + p1.getAge());
        System.out.println("Balance :" + p1.getBalance());

    }
}
