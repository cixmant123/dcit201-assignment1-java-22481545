// Name: Prince Adonu | Student ID: 22481545 | Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
     if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number format. It should start with '0' followed by 9 digits.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("Pin should be an exactly 4-digit number.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }
    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");

    }
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        System.out.println("Deposited: $" + amount);
        return true;
    }
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || withdrawnToday + amount > 
        DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || !withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }
    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        String hidden = phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
        return ownerName + " (" + hidden + "): GHS " +
         String.format("%.2f", balance);
    }
}
