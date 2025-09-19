package loop;

public class ForEach {
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 5, 10, 101, 120, 25, 310};

        //for each
        int sum = 0;
        for(int num: numbers) { //num=10
            sum += num;
          //  System.out.println(num);
        }
        System.out.println("Total sum is: "+sum);
    }
}
