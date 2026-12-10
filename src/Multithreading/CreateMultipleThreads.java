package Multithreading;

// 3. Create Multiple Threads
public class CreateMultipleThreads extends Thread {

    private String task;

    // Constructor with parameter
    public CreateMultipleThreads(String task) {
        this.task = task;
    }

    @Override
    public void run() {
        System.out.println(task + " executed by: "+Thread.currentThread().getName());
    }


    public static void main(String[] args) {
        // manually creating Multiple(5) Threads
        CreateMultipleThreads t1 = new CreateMultipleThreads("Task 1");
        CreateMultipleThreads t2 = new CreateMultipleThreads("Task 2");
        CreateMultipleThreads t3 = new CreateMultipleThreads("Task 3");
        CreateMultipleThreads t4 = new CreateMultipleThreads("Task 4");
        CreateMultipleThreads t5 = new CreateMultipleThreads("Task 5");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

    }
}
