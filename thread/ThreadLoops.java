package thread;

class MyThread extends Thread {

    public void run() {
       // System.out.println("Run method: "+Thread.currentThread().getName());
        for(int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
            System.out.println("First thread: "+i);
        }
    }
}
public class ThreadLoops {

    public static void main(String[] args) {
        System.out.println("Main method: "+Thread.currentThread().getName());
        MyThread myThread = new MyThread();
        myThread.start(); // run()

        MyThread mySecondThread = new MyThread();
        mySecondThread.start();

        System.out.println("Main thread continues its job");
        System.out.println("Main thread completed its job");

        //MyThread myThirdThread = new MyThread();
        //myThirdThread.start();
    }
}
