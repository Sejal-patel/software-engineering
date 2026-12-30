package design_patterns.factory.with_pattern.transaction;

public class NoSqlTransaction implements Transaction {
    
    public void runTransaction() {
        System.out.println("Executing NoSQL transaction");
    }

    @Override
    public void executeTransaction() {
        runTransaction();
    }
}
