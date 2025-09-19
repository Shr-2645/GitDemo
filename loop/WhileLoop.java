package loop;

public class WhileLoop {
    public static void main(String[] args) {
        int i =1;
        int sum = 0;
        while(i <= 5) {
            //body of loop
        //    System.out.println("Shraddha Bijukchhe");
            sum += i;
            i++;
        }
        System.out.println("Total sum is: "+sum);
    }
}
