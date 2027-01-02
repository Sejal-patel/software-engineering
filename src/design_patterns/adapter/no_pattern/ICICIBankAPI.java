package design_patterns.adapter.no_pattern;

public class ICICIBankAPI {

    public ICICIBankAPI() {
        System.out.println("ICICIBankAPI initialized");
    }
    
    public double fetchBalance(BankAccount account) {
        return account.getBalance();
    }

    public void pay(BankAccount sender, BankAccount receiver, double amount) {
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
    }
}
