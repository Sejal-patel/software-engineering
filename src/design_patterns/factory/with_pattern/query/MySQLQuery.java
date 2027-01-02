package design_patterns.factory.with_pattern.query;

public class MySQLQuery implements Query {
    
    public void execute() {
        System.out.println("Executing MySQL query");
    }

    @Override
    public void executeQuery() {
        execute();
    }
}
