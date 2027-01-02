package design_patterns.adapter.no_pattern;

public class Phonepe {
    private YesBankAPI yesBankAPI;
    
    public Phonepe() {
        this.yesBankAPI = new YesBankAPI();
    }

    public void upiTransaction(BankAccount sender, BankAccount receiver, double amount) {

        if (yesBankAPI.checkBalance(sender) < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        yesBankAPI.sendMoney(sender, receiver, amount);
        System.out.println("Transaction successful: " + amount + " transferred from " + sender.getHolder() + " to " + receiver.getHolder());
    }
}
