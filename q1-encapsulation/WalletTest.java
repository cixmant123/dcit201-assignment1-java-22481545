// Name: Prince Adonu | Student ID: 22481545 | Question 1
public class WalletTest {
        public static void main(String[] args) {
        // Create a MoMoWallet instance
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0207654321", "5678");

        System.out.println("Valid deposits: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong Pin withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("More than balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Transfer to null : " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Change Pin: " + ama.changePin("1234", "4321"));
        System.out.println("Change Pin with wrong old pin: " + ama.changePin("4321", "12"));
    

    try {
        new MoMoWallet("Test", "12345", "1111");
    } catch (IllegalArgumentException e) {
        System.out.println("Caught exception for invalid phone number: " + e.getMessage());
    }
    try {
        new MoMoWallet("Test", "0241234567", "11");
    } catch (IllegalArgumentException e) {
        System.out.println("Caught exception for invalid pin: " + e.getMessage());
    }
    System.out.println(ama + "| Transactions: " + ama.getTransactionCount());
    System.out.println(kofi + "| Transactions: " + kofi.getTransactionCount());
 }
}