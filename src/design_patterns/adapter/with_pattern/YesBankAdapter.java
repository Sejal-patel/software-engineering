package design_patterns.adapter.with_pattern;

import java.util.UUID;

import design_patterns.adapter.no_pattern.BankAccount;

public class YesBankAdapter implements BankAPI {
    
    private YesBankAPI yesBankAPI;

    public YesBankAdapter() {
        this.yesBankAPI = new YesBankAPI(); // Yes Bank Adapter can directly depend on the Yes Bank API.
    }

    public double fetchBalance(BankAccount account) {
        return yesBankAPI.checkBalance(account);
    }
    
    public void doTransaction(BankAccount sender, BankAccount receiver, double amount) {
        System.out.println("Transaction successful will be completed through Yes Bank");
        String token = UUID.randomUUID().toString();
        yesBankAPI.sendMoney(sender, receiver, amount, token);
    }
}
