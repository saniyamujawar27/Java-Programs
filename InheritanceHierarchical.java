import java.util.Scanner;

class animal{
    public String animalName;

    public void getAnimalData(Scanner sc)
    {
        System.out.println("Enter animal name :");
        animalName = sc.nextLine();
    }
}

class dog extends animal{
    public String dogBreed;
    public String sound;

    public void getDogData(Scanner sc)
    {
        System.out.println("Enter dog breed :");
        dogBreed = sc.nextLine();

        System.out.println("Sound :");
        sound = sc.nextLine();
    }
    public void display()
    {
        System.out.println("Dog name :" + animalName);
        System.out.println("Dog Breed :" + dogBreed);
        System.out.println("Sound :" + sound);
    }
    
}

class cat extends animal{
    public String catBreed;
    public String sound;

    public void getCatData(Scanner sc)
    {
        System.out.println("Enter cat breed :");
        catBreed = sc.nextLine();

        System.out.println("Sound :");
        sound = sc.nextLine();
    }
    public void display()
    {
        System.out.println("Cat name :" + animalName);
        System.out.println("cat Breed :" + catBreed);
        System.out.println("Sound :" + sound);
    }
}

public class InheritanceHierarchical {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        dog d1 = new dog();

        d1.getAnimalData(sc);
        d1.getDogData(sc);

        System.out.println("------Dog Detail------");
        d1.display();


        cat c = new cat();

        c.getAnimalData(sc);
        c.getCatData(sc);

        System.out.println("------Cat Detail------");
        c.display();
    }
}
