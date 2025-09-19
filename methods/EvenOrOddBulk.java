package methods;

public class EvenOrOddBulk {
    public static void checkEvenOrOddBulk(int[] nums) {
        for(int num : nums) {
            if (num % 2 == 0) { //method body, method definition
                System.out.println(num + " is even.");
            } else {
                System.out.println(num + " is odd.");
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {5,8,29,32,4,66}; //Array declaration + initialization
        String test = "afsd";
        checkEvenOrOddBulk(numbers);
    }
}
