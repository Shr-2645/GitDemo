package thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
       // ExecutorService executor = Executors.newSingleThreadExecutor();
        ExecutorService executor = Executors.newFixedThreadPool(5);
        Runnable task1 = () -> {
            for(int i = 1; i <= 5; i++) {
                try {
                        Thread.sleep(2000);
                        System.out.println(Thread.currentThread().getName() + " " + i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+ " "+ i);
            }
        };

        Runnable task2 = () -> {
            for(int i = 1; i <= 5; i++) {
                try {
                    Thread.sleep(2000);
                    System.out.println(Thread.currentThread().getName() + " " + i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+ "::"+ (i*i));
            }
        };

        executor.submit(task1);
        executor.submit(task2);
        System.out.println(Thread.currentThread().getName()+" Program ended.");
    }

    }


