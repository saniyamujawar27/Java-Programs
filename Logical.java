public class Logical {
    public static void main(String args[])
    {
        int x = 34;
        int y = 88;
        int z = 28;

        boolean result = x>y && z<y;
        boolean result1 = x>y || z<y;
        
        System.out.println(result);
        System.out.println(result1);
    }
}
