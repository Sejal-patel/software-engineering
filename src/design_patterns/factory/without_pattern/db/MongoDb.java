package design_patterns.factory.without_pattern.db;

import design_patterns.factory.without_pattern.query.NoSQLQuery;
import design_patterns.factory.without_pattern.query.Query;
import design_patterns.factory.without_pattern.transaction.NoSqlTransaction;
import design_patterns.factory.without_pattern.transaction.Transaction;

public class MongoDb extends Database{
    
    public NoSQLQuery makeQuery() {
        return new NoSQLQuery();
    }

    @Override
    public Query createQuery() {
        // TODO Auto-generated method stub
        return makeQuery();
    }

    @Override
    public Transaction createTransaction() {
        // TODO Auto-generated method stub
        return new NoSqlTransaction();
    }
}
