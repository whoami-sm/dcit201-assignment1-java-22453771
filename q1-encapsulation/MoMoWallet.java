public class MoMoWallet {
        private String ownerName;
        private String phoneNumber;
        private String pin;
        private double balance;
        private double withdrawnToday;
        private int transactionCount;
        public static final double DAILY_LIMIT = 5000.0;


public MoMoWallet (String ownerName, String phoneNumber, String pin) {

    // validating the phone number before storing anything
    /*
    task was to throw an IllegalArgumentException is the phone number does not start with 0 and is less than 10 digits. However, it is obvious that the phone number must be digits and so we check that and also we go on to check if the phone number does not contain anything at all, that is if the phone number is null.
    This highlights the nuances of handling exceptions ins programmes, sometimes you know what you do not want to happen and so you handle then but you must also think of the exceptions or the loopholes that might exist but you wouldn't know about.
    */
    if (phoneNumber == null) {
        throw new IllegalArgumentException("Phone nunber is null.");
    }
    if (phoneNumber.length() != 10) {
        throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
    }
    if (phoneNumber.charAt(0) != '0') {
        throw new IllegalArgumentException("Phone number must start with 0");
    }
    for (int i = 0; i < phoneNumber.length(); i++) {
        if(!Character.isDigit(phoneNumber.charAt(i))) {
            throw new IllegalArgumentException("Phone number must contain only digits");
        }
    }

    // validating the the pin as well before storing anything 
    if (pin.length() != 4) {
        throw new IllegalArgumentException("The pin must be 4 digits.");
    }
    
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0; 
}


}