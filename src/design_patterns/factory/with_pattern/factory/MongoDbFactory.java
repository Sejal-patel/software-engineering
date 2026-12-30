package design_patterns.factory.with_pattern.factory;
import design_patterns.factory.with_pattern.query.NoSQLQuery;
import design_patterns.factory.with_pattern.query.Query;
import design_patterns.factory.with_pattern.transaction.NoSqlTransaction;
import design_patterns.factory.with_pattern.transaction.Transaction;

public class MongoDbFactory extends DatabaseFactory {

    @Override
    public Query createQuery() {
        return new NoSQLQuery();
    }

    @Override
    public Transaction createTransaction() {
        return new NoSqlTransaction();
    }
}
