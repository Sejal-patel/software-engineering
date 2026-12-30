package design_patterns.factory.with_pattern.db;

import design_patterns.factory.with_pattern.factory.DatabaseFactory;

public abstract class Database {
    
    int poolSize;
    String password;
    String url;

    public void increasePoolSize() {
        poolSize +=5;
    }

    public void createConnection() {
        System.out.println("Creating database connection");
    }
    
    public abstract DatabaseFactory createDatabaseFactory();
}
