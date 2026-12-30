package design_patterns.factory.without_pattern.query;

public class NoSQLQuery implements Query {
    
    public void runQuery() {
        System.out.println("Executing MongoDB query");
    }
    
    @Override
    public void executeQuery() {
        runQuery();
    }
}
