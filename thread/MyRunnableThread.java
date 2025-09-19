package thread;

public class MyRunnableThread implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        } catch (InterruptedException e) {
        }
    }

    public static void main(String[] args) {
        System.out.println("Program started");
        MyRunnableThread runnable1 = new MyRunnableThread();
        MyRunnableThread runnable2 = new MyRunnableThread();
        Thread childThread1 = new Thread(runnable1, "Child Thread1");
        childThread1.start();

        Thread childThread2 = new Thread(runnable2, "Child Thread2");
        childThread2.start();

        System.out.println(Thread.currentThread().getName() + " Program running......");
        System.out.println(Thread.currentThread().getName() + " Program ended");
    }
}
