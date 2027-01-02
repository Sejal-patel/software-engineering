package design_patterns.adapter.with_pattern;

import design_patterns.adapter.no_pattern.BankAccount;

public class Phonepe {
    
    BankAPI bankAPI;

    public Phonepe(BankAPI bankAPI) {
        this.bankAPI = bankAPI; // Example: Phonepe can use ICICI Bank Adapter by default.
    }

    public void upiTransaction(BankAccount sender, BankAccount receiver, double amount) {
        if(bankAPI.fetchBalance(sender) < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        bankAPI.doTransaction(sender, receiver, amount);
    }

}
