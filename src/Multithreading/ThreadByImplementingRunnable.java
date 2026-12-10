package Multithreading;

// 2. Create a Thread by Implementing Runnable

public class ThreadByImplementingRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Running inside Runnable :: "+ Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new ThreadByImplementingRunnable());
        t1.start();
    }
}
