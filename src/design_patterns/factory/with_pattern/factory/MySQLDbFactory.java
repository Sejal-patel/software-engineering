package design_patterns.factory.with_pattern.factory;
import design_patterns.factory.with_pattern.query.MySQLQuery;
import design_patterns.factory.with_pattern.query.Query;
import design_patterns.factory.with_pattern.transaction.SqlTransaction;
import design_patterns.factory.with_pattern.transaction.Transaction;

public class MySQLDbFactory extends DatabaseFactory {

    @Override
    public Query createQuery() {
        return new MySQLQuery();
    }

    @Override
    public Transaction createTransaction() {
        return new SqlTransaction();
    }
}
