package design_patterns.adapter.no_pattern;

public class YesBankAPI {

    public YesBankAPI() {
        System.out.println("YesBankAPI initialized");
    }
    
    public double checkBalance(BankAccount account) {
        return account.getBalance();
    }

    public void sendMoney(BankAccount sender, BankAccount receiver, double amount) {
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
    }

}
