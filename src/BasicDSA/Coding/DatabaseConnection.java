package BasicDSA.Coding;

public class DatabaseConnection {
    private static volatile DatabaseConnection instance;

    // private constructor
    private DatabaseConnection() {
        if (instance != null) {
            throw new IllegalStateException("Use getInstance()");
        }
        System.out.println("Connection created.");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }

        return instance;
    }
    public void query(String sql) {
        System.out.println("Running: " + sql);
    }

    static void main() {
        DatabaseConnection c1 = DatabaseConnection.getInstance();
        DatabaseConnection c2 = DatabaseConnection.getInstance();
        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c1 == c2);
    }

}
