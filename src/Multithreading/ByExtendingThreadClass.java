package Multithreading;

// Steps:
// Extend the Thread class and override the run() method.
// Create an instance of the subclass and call the start() method to initiate the thread.

// Rules:
// Do not call the run() method directly; it will execute in the current thread instead of creating a new one.
// A Thread object can be started only once. Attempting to start a thread again will throw an IllegalThreadStateException.

public class ByExtendingThreadClass extends Thread {

    @Override
    public void run() {
        for (int i=1; i<=5; i++){
            System.out.println(i +" Achieving Multithreading by extending Thread class");
        }
        System.out.println("It will return current thread name "+Thread.currentThread().getName());
//        public void addition(){
//            int result = 5 + 5;
//            System.out.println(result);
//        }
    }

    public static void main(String[] args) {

        ByExtendingThreadClass obj = new ByExtendingThreadClass();
        obj.start();
    }
}
