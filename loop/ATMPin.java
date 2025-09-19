package loop;

public class ATMPin {
    public static void main(String[] args) {
        int incorrectPinCount = 0;
        do {
            System.out.println("Enter pin: ");
            incorrectPinCount++;
        } while (incorrectPinCount <= 4);;
    }
}
