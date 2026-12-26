public class MoMoWallet {
    private String ownerName;
    private String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // validating the phone number before storing anything
        if (phoneNumber == null) {
            throw new IllegalArgumentException("Phone number is null.");
        }
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
        if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must start with 0.");
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (!Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("Phone number must contain only digits.");
            }
        }

        // validating the pin as well before storing anything
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("The pin must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // a pin is valid only if it is not null, has 4 characters and every character is a digit
    private static boolean isValidPin(String pin) {
        if (pin == null || pin.length() != 4) {
            return false;
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > this.balance) {
            return false;
        }
        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) {
            return false;
        }
        if (to == this) {
            return false;
        }
        // withdraw() checks the pin, the amount, the balance and the daily limit
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // getters: there is deliberately no setBalance() and no getPin()
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        // keep the first 3 and the last 3 digits, hide the middle 4
        String maskedPhone = phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
        return ownerName + " (" + maskedPhone + "): GHS " + String.format("%.2f", balance);
    }
}
