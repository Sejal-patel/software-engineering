package design_patterns.adapter.with_pattern;

// this is a Simple Factory class
public class BankFactory {
    
    public static BankAPI getBank(String bankName) {

        if (bankName.equalsIgnoreCase("icici")){
            return new ICICIBankAdapter();
        }
        else if (bankName.equalsIgnoreCase("yes bank")) {
            return new YesBankAdapter();
        }
        else {
            throw new RuntimeException("Unsupported bank: " + bankName);
        }
    }
}
