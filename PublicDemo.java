import java.util.Scanner;

public class PublicDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

       if (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female")) {
           System.out.println("Gender is "+gender);
       } else {
           System.out.println("Invalid gender, valid gender is male or female");
       }
      //  System.out.println("Hello");
      //  System.out.println("Shraddha");

    }
}
