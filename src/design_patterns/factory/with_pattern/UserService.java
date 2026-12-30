package design_patterns.factory.with_pattern;

import design_patterns.factory.with_pattern.db.Database;
import design_patterns.factory.with_pattern.factory.DatabaseFactory;
import design_patterns.factory.with_pattern.query.Query;
import design_patterns.factory.with_pattern.transaction.Transaction;

public class UserService {
    private final DatabaseFactory databaseFactory;

    public UserService(Database database) {
        this.databaseFactory = database.createDatabaseFactory();
    }

    public void signUp() {
        Query query = databaseFactory.createQuery();
        query.executeQuery();
    }

    public void doTransaction() {
        Transaction transaction = databaseFactory.createTransaction();
        transaction.executeTransaction();
    }
}
