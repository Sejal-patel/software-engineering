package design_patterns.factory.with_pattern.db;

import design_patterns.factory.with_pattern.factory.DatabaseFactory;
import design_patterns.factory.with_pattern.factory.MongoDbFactory;

public class MongoDb extends Database{

    @Override
    public DatabaseFactory createDatabaseFactory() {
        return new MongoDbFactory();
    }
    
}
