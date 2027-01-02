package design_patterns.adapter.with_pattern;

import design_patterns.adapter.no_pattern.BankAccount;

public interface BankAPI {
    
    double fetchBalance(BankAccount account);

    void doTransaction(BankAccount sender, BankAccount receiver, double amount);
}
