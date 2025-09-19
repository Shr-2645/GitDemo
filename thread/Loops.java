package thread;

public class Loops {
    public static void main(String[] args) throws InterruptedException {
        //main thread
        System.out.println(Thread.currentThread().getName());

        System.out.println("First Loop");
        for(int i = 1; i <= 5; i++) {
            Thread.sleep(1000);
            System.out.println(i);
        }

        System.out.println("\nSecond Loop");
        for(int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
