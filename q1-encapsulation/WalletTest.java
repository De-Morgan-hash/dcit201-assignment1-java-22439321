public class WalletTest {
    
    public static void main(String[] args) {
    MomoWallet w1 = new MomoWallet("Kwame Mensah", "0244123456", "9945");
    MomoWallet w2 = new MomoWallet("Joyce Blessing", "0559876543", "0023");

    System.out.printf("--- DEPOSITS ---\n");
    System.out.printf("Valid Deposit (GHS 6000) \n", w1.deposit(6000.00));
    System.out.printf("Invalid Deposit (GHS -50) \n", w2.deposit(-50.00));


    System.out.printf("\n--- WITHDRAWALS ---\n");
    System.out.printf("Wrong PIN withdrawal\n", w1.withdraw(200.00, "9999"));
    System.out.printf("Successful withdrawal (GHS 500)\n", w1.withdraw(500, "9945"));
    System.out.printf("Exceeds daily limit (GHS 4800)\n", w1.withdraw(4800, "9945"));
    System.out.printf("Larger than balance (GHS 10000)\n", w1.withdraw(10000, "9945"));


    System.out.printf("\n--- TRANSFER ---\n");
    System.out.printf("Transfer GHS 1200 from Kwame to Joyce\n", w1.transfer(w2, 1200.00, "0023"));

    System.out.printf("\n--- CHANGE PIN ---\n");
    System.out.printf("Changing Kwame's pin to 4583\n", w1.changePin("9945", "4583"));
    System.out.printf("Withdraw GHS 200 with new pin\n", w1.withdraw(200, "4583"));

    System.out.printf("\n--- INVALID PHONE NUMBER ---\n");
    try {
        MomoWallet invalidWallet = new MomoWallet("Kofi Agyei", "2233345", "1111");
    } catch (IllegalArgumentException e) {
        System.out.printf("Caught expected error: %s\n", e.getMessage());
    }

    System.out.printf("\n--- FINAL WALLET STATES ---\n");
    System.out.printf("%s | Transactions: %d\n", w1, w1.getTransactionCount());
    System.out.printf("%s | Transactions: %d\n", w2, w2.getTransactionCount());
    }
}