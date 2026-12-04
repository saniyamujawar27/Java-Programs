class flower{
    void flo(){
        System.out.println("Flowers are beautiful..!!");
    }
}
class rose extends flower
{
    void ros()
    {
        System.out.println("rose are red");
    }
}

public class InheritanceSingle{
    public static void main(String[] args) {
        rose r1 = new rose();
        r1.flo();
        r1.ros();
    }
}
