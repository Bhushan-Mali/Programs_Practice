package constructor;

//create thread safe and lazy loaded singleton class
public class Singleton {

    //private constructor
    private Singleton() {
        System.out.println("Object is created");
    }
    //private instance
    private static volatile Singleton instance;

    //public static method to create object
    public static Singleton getInstance() {
        // 1.Lazily loaded object creation
//        if (instance == null) {
//            instance = new Singleton();
//        }
        // 2.Lazy loading + Thread safety
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton.getInstance();
    }

}
