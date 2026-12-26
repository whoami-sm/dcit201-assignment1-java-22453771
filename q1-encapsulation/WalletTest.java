public class WalletTest {
    public static void main (String[] args) {

        // creating two valid wallets
        System.out.println("Creating wallets");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1111");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0509876543", "2222");
        printWallet(ama);
        printWallet(kofi);

        // trying to create wallets with invalid phone numbers and pins
        System.out.println();
        System.out.println("Invalid constructor input");
        tryCreate("Bad Start", "1241234567", "1234");
        tryCreate("Too Short", "024123", "1234");
        tryCreate("Letters", "02412345ab", "1234");
        tryCreate("Bad Pin", "0241234567", "12a4");

        // testing deposit
        System.out.println();
        System.out.println("Deposits");
        System.out.println("Ama deposits 8000: " + ama.deposit(8000));
        System.out.println("Ama deposits 0: " + ama.deposit(0));
        System.out.println("Ama deposits -50: " + ama.deposit(-50));
        printWallet(ama);

        // testing withdraw
        System.out.println();
        System.out.println("Withdrawals");
        System.out.println("Ama withdraws 1000 with wrong pin: " + ama.withdraw(1000, "9999"));
        System.out.println("Ama withdraws 0: " + ama.withdraw(0, "1111"));
        System.out.println("Ama withdraws 9000, more than her balance: " + ama.withdraw(9000, "1111"));
        System.out.println("Ama withdraws 3000: " + ama.withdraw(3000, "1111"));
        System.out.println("Ama withdraws 2500, which would pass the daily limit: " + ama.withdraw(2500, "1111"));
        printWallet(ama);

        // testing transfer
        System.out.println();
        System.out.println("Transfers");
        System.out.println("Ama transfers 500 to null: " + ama.transfer(null, 500, "1111"));
        System.out.println("Ama transfers 500 to herself: " + ama.transfer(ama, 500, "1111"));
        System.out.println("Ama transfers 500 to Kofi with wrong pin: " + ama.transfer(kofi, 500, "0000"));
        System.out.println("Ama transfers 1500 to Kofi: " + ama.transfer(kofi, 1500, "1111"));
        System.out.println("Ama transfers 600 to Kofi, which would pass the daily limit: " + ama.transfer(kofi, 600, "1111"));
        printWallet(ama);
        printWallet(kofi);

        // testing changePin
        System.out.println();
        System.out.println("Changing the pin");
        System.out.println("Kofi changes pin with wrong old pin: " + kofi.changePin("0000", "3333"));
        System.out.println("Kofi changes pin to 33a3: " + kofi.changePin("2222", "33a3"));
        System.out.println("Kofi changes pin to 3333: " + kofi.changePin("2222", "3333"));
        System.out.println("Kofi withdraws 100 with old pin: " + kofi.withdraw(100, "2222"));
        System.out.println("Kofi withdraws 100 with new pin: " + kofi.withdraw(100, "3333"));
        printWallet(kofi);

        // testing toString
        System.out.println("Printing the wallets with toString");
        System.out.println(ama);
        System.out.println(kofi);
    }

    // prints the details of a wallet using only its getters
    static void printWallet (MoMoWallet wallet) {
        System.out.println("Owner: " + wallet.getOwnerName());
        System.out.println("Phone number: " + wallet.getPhoneNumber());
        System.out.println("Masked phone number: " + wallet.getMaskedPhone());
        System.out.println("Balance: " + wallet.getBalance());
        System.out.println("Transactions: " + wallet.getTransactionCount());
        System.out.println();
    }

    // tries to create a wallet and prints the error message if the constructor rejects it
    static void tryCreate (String name, String phoneNumber, String pin) {
        try {
            new MoMoWallet(name, phoneNumber, pin);
            System.out.println(name + ": created");
        }
        catch (IllegalArgumentException e) {
            System.out.println(name + ": rejected, " + e.getMessage());
        }
    }
}
