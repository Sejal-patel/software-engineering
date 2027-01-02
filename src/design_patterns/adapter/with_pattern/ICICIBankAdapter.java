package design_patterns.adapter.with_pattern;
import design_patterns.adapter.no_pattern.BankAccount;

public class ICICIBankAdapter implements BankAPI {

    private ICICIBankAPI iciciBankAPI;

    public ICICIBankAdapter() {
        this.iciciBankAPI = new ICICIBankAPI(); // ICICI Bank Adapter can directly depend on the ICICI Bank API.
    }

    public double fetchBalance(BankAccount account) {
        return iciciBankAPI.checkBalance(account);
    }

    public void doTransaction(BankAccount sender, BankAccount receiver, double amount) {
        System.out.println("Transaction successful will be completed through ICICI Bank");
        iciciBankAPI.sendMoney(sender, receiver, amount);
    }
}
