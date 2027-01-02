package design_patterns.factory.without_pattern;

import design_patterns.factory.without_pattern.db.Database;
import design_patterns.factory.without_pattern.db.MySQLDb;
import design_patterns.factory.without_pattern.db.MongoDb;

public class Client {

    public static Database connectDatabase(String dbType) {
        if (dbType.equals("MySQL")) {
            return new MySQLDb();
        }
        else if (dbType.equals("MongoDB")) {
            return new MongoDb();
        }
        else {
            throw new IllegalArgumentException("Unsupported database type: " + dbType);
        }
        // Add other database types here
    }
    public static void main(String[] args) {
        
        // Method - 1
        // UserService userService = new UserService();
        // userService.signUp();

        // Method - 2
        Database db = connectDatabase("MySQL");
        UserService userService = new UserService(db);
        userService.signUp();
    }
}
