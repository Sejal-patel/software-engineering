package design_patterns.factory.with_pattern.factory;

import design_patterns.factory.with_pattern.query.Query;
import design_patterns.factory.with_pattern.transaction.Transaction;

public abstract class DatabaseFactory {

    public abstract Query createQuery();

    public abstract Transaction createTransaction();
    
}
