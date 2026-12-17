public class BankClient {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        System.out.println("BankAccount object created successfully." + account);
        account.balance = 1000.0;
        account.ownerName = "Alice Smith";
        System.out.println(account.balance);
        System.out.println(account.ownerName);

        account.deposit(500.0);
        account.withdraw(200.0);

        BankAccount account2 = new BankAccount(2000.0, "Bob Johnson");
        System.out.println("BankAccount object created successfully." + account2);
    }
}
