package Multithreading;

// Steps:
// Implement Runnable interface and override the run() method.
// Pass the implementation of Runnable to a Thread object and call its start() method.

// Note:
// Use this approach when your class needs to extend another class since Java does not support multiple inheritance.

public class ByImplementingRunnableInterface implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ". Achieving Multithreading by implementing Runnable interface");
        }
    }

    public static void main(String[] args) {

        // created obj of Thread class and passed obj of our main class as a parameter
        Thread obj = new Thread(new ByImplementingRunnableInterface());
        obj.start();
    }

}
