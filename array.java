public class array {
    public static void main(String args[])
    {
        //here directly value store in array. using index we directly access element from array.
        //int arr[] = {5, 6, 2, 5, 7};
        //System.out.println(arr[0]);
        
        /*Here we create array but ot assign element we just 
        give the size of array, so dynamically we can assign value using index */
        int arr[] = new int[3];
        arr[0] = 58;
        arr[1] = 89;
        arr[2] = 34;

        for(int i=0; i<=2; i++)
        {
            System.out.println(arr[i]);
        }
        
        /*System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);*/
    }
}
