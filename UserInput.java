import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
//       String name = "Laxmi";
//        byte age = 30;

     //   String name;
      //  byte age;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your full name: ");
        //name = sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        byte age = sc.nextByte();

        System.out.print("Do you have a car? ");
        boolean hasACar = sc.nextBoolean();

        sc.nextLine();

        System.out.println("Enter your gender: "); //M/F
        char gender = sc.nextLine().charAt(0); //Male

        System.out.println("Hello "+name+ ", your age is "+age);
        System.out.println("Gender: "+gender);
        System.out.println("Have a car? "+hasACar);

    }
}
