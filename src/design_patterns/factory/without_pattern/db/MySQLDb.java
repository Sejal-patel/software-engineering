package design_patterns.factory.without_pattern.db;
import design_patterns.factory.without_pattern.query.MySQLQuery;
import design_patterns.factory.without_pattern.transaction.Transaction;
import design_patterns.factory.without_pattern.transaction.SqlTransaction;

public class MySQLDb extends Database{
    
    public MySQLQuery createQuery() {
        return new MySQLQuery();
    }

    @Override
    public Transaction createTransaction() {
        // TODO Auto-generated method stub
        return new SqlTransaction();
    }
}
