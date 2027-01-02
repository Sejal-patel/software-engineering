package design_patterns.adapter.with_pattern;

import design_patterns.adapter.no_pattern.BankAccount;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String bankName = scanner.nextLine();
        BankAPI bankAPI = BankFactory.getBank(bankName);

        Phonepe phonepe = new Phonepe(bankAPI);

        BankAccount sender = new BankAccount("Virat", "123", 1000);
        BankAccount receiver = new BankAccount("Rohit", "456", 500);

        phonepe.upiTransaction(sender, receiver, 200);
    }
}
