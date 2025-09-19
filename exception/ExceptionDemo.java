package exception;

public class ExceptionDemo {
  //run garnu vanda agadi nai ayeko error lai compile time error/checked exception
  //run vayepaxi ayeko error lai  unchecked exception
    public static void main(String[] args) {
        int num1 = 5, num2 = 1;
        String name = "SSSSS";
        int[] nums = {1,2,3};
        System.out.println("Program started");
        try {
            System.out.println(name.length());
            System.out.println(num1/num2);
            System.out.println(nums[3]);
          //  System.out.println();
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException ex) {
            ex.printStackTrace(); //yo code le k error kata ako xa vanera detail ma dekhauxa
            System.out.println("Exception occured"+ex.getMessage());
        } catch (NullPointerException e) {
            e.printStackTrace();
            System.out.println("Hey Exception occured "+e.getMessage());
        } catch(Exception e) {
            e.printStackTrace();
            System.out.println("global exception handling");
        } finally {
            System.out.println("Finally block executed");
        }
        System.out.println("Program finished");
    }
}
