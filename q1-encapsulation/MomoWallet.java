// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321


public class MomoWallet { 

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.balance = 0;

        if ((this.phoneNumber.charAt(0) != "0" && this.phoneNumber.length() != 10) && this.pin.length() != 4) {
            throw new IllegalArgumentException();
        } else {
            this.phoneNumber = phoneNumber;
            this.pin = pin;
        }
    }

    boolean deposit(double amount) {
        if (amount <= 0) {
            System.err.println("Invalid amount to be deposited.");
            return false;
        }

        this.balance += amount;
    }

    boolean withdraw(double amount, String pin) {

        if (pin != this.pin) {
            Sytem.err.println("Invalid pin number");
            return false;
        }

        if (amount <= 0 || amount > this.balance) {
            System.err.println("Invalid amount to withdraw");
            return false;
        }

        if (amount > DAILY_LIMIT) {
            System.err.println("Amount exceeds daily limit");
            return false;
        }

        this.withdrawnToday = amount;
        this.balance -= amount;
        
        return true;
    }


    boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || pin != this.pin) {
            System.err.println("Null receiver detected/Wrong pin input");
            return false;
        }

        boolean withdrawFrom = this.withdraw(amount, pin);

        if (withdrawFrom == true) {
            amountWithdrawFrom = this.withdrawnToday;
            to.deposit(amountWithdrawFrom);
            this.transactionCount += 1;
            to.transactionCount += 1;
        }
    }
}