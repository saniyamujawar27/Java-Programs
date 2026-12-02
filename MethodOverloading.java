class  addition{
    public int add(int n1, int n2)
    {
        return n1 + n2;
    }
    public int add(int n1, int n2, int n3)
    {
        return n1 + n2 + n3;
    }
    public float add(float n1, int n2)
    {
        return n1 + n2;
    }
}
public class MethodOverloading {

    public  static void main(String args[])
    {
        addition obj = new addition();
        float ans = obj.add(3.6f, 4);
        System.out.println(ans);
    }
}
