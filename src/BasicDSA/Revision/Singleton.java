package BasicDSA.Revision;

public class Singleton {
    private static volatile Singleton instance;

    // private constructor
    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public void show() {
        System.out.println("Hello from Singleton !!!");
    }

    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance();
        obj1.show();

        Singleton obj2 = Singleton.getInstance();
        obj2.show();

        System.out.println(obj1 == obj2);
    }
}
