package Multithreading;

// 1. Create a Thread by Extending Thread Class
public class ThreadByExtendingThreadClass extends Thread {

    @Override
    public void run() {
        System.out.println("Thread id running :: "+ Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        ThreadByExtendingThreadClass t1 = new ThreadByExtendingThreadClass();
        t1.start();
    }
}
