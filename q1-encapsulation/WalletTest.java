// Name: Afrane Osborn | ID: 22483938 | Question 1: Encapsulation Test

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Afrane Osborn", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Ama Mensah", "0209876567", "4321");

        System.out.println("Valid deposit: " + w1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + w1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + w1.withdraw(200.0, "9999"));
        System.out.println("Valid withdraw (500): " + w1.withdraw(500.0, "1234"));
        System.out.println("Transfer w1 -> w2 (1000): " + w1.transfer(w2, 1000.0, "1234"));
        System.out.println("Withdraw > balance: " + w2.withdraw(5000.0, "4321"));
        System.out.println("Withdraw > daily limit: " + w1.withdraw(4000.0, "1234"));
        System.out.println("Change PIN: " + w1.changePin("1234", "2468"));

        try {
            new MoMoWallet("Bad User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(w1 + " | Txns: " + w1.getTransactionCount());
        System.out.println(w2 + " | Txns: " + w2.getTransactionCount());
    }
}
    

