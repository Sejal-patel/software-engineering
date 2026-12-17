public class BankAccount {

    double balance;
    String ownerName;

    public BankAccount(){
        // this.balance = 0.0;
        // this.ownerName = "";
        // either you can initialize the variables here or leave it to default values. In this case, we are leaving it to default values.
    }

    public BankAccount(double balance, String ownerName){
        this.balance = balance;
        this.ownerName = ownerName;
    }

    public String getOwnerName(){
        return this.ownerName;
    }

    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public void deposit(double amount){
        this.balance += amount;
        System.out.println("Owner Name: " + this.ownerName);
        System.out.println("Updated balance: " + this.balance);
    }

    public void withdraw(double amount){
        System.out.println("Current balance: " + this.balance);
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            System.out.println("Updated balance: " + this.balance);
        }
    }

}
