package design_patterns.adapter.no_pattern;

public class Client {
    public static void main(String[] args) {
        BankAccount sender = new BankAccount("Virat","1234567890", 1000);
        BankAccount receiver = new BankAccount("Rohit","0987654321", 500);

        Phonepe phonepe = new Phonepe();
        phonepe.upiTransaction(sender, receiver, 200);

        System.out.println("Sender balance: " + sender.getBalance());
        System.out.println("Receiver balance: " + receiver.getBalance());
    }
}
