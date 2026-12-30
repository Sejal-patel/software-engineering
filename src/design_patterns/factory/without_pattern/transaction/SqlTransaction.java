package design_patterns.factory.without_pattern.transaction;

public class SqlTransaction implements Transaction {

    public void runSQLTransaction() {
        System.out.println("Executing SQL transaction");
    }
    
    @Override
    public void executeTransaction() {
        runSQLTransaction();
    }
}
