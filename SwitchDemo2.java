import java.util.Scanner;

public class SwitchDemo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.print("Enter day name: ");
            String day = sc.nextLine();

            switch(day.toUpperCase()) {
                case "SATURDAY":
                case "SUNDAY":
                    System.out.println("Weekend");
                    break;
                case "MONDAY":
                case "TUESDAY":
                case "WEDNESDAY":
                case "THURSDAY":
                case "FRIDAY":
                    System.out.println("Weekday");
                    break;
                default:
                    System.out.println("Please enter valid date");
                    break;
            }

    }
}
