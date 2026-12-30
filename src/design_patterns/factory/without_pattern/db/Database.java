package design_patterns.factory.without_pattern.db;

import design_patterns.factory.without_pattern.query.Query;
import design_patterns.factory.without_pattern.transaction.Transaction;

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

    public abstract Query createQuery();

    public abstract Transaction createTransaction();
    
}
