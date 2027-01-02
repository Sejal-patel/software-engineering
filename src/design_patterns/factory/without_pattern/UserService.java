package design_patterns.factory.without_pattern;

import design_patterns.factory.without_pattern.db.Database;
import design_patterns.factory.without_pattern.db.MySQLDb;
import design_patterns.factory.without_pattern.query.Query;
import design_patterns.factory.without_pattern.transaction.Transaction;

public class UserService {
    
    // Method - 1: without Database, Query and Transaction interfaces, 
    // private MySQLDb db; // for MongoDB you need to change

    // public UserService() {
    //     this.db = new MySQLDb(); // need to change
    // }

    // public void signUp() {
    //     MySQLQuery q = db.createQuery(); // need to change this to NoSQLQuery q = db.makeQuery(); for MongoDB
    //     q.execute();
    // }

    // Method - 2: with Database, Query and Transaction interfaces, you can use any database implementation without changing this class

    private Database db;

    public UserService(Database db) {
        this.db = db;
    }

    public void signUp() {
        db.createConnection();
        Query query = db.createQuery();
        query.executeQuery();
    }

    public void doTransaction() {
        db.createConnection();
        Transaction transaction = db.createTransaction();
        transaction.executeTransaction();
    }
}
