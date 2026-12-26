public class SmsNotification extends Notification implements Schedulable {


public SmsNotification (String phoneNumber, String message) {
    super(phoneNumber, message);
}

@Override
public String getChannel () {
    return "SMS";
}

// a valid phone number is 10 digits starting with 0, the same check as the wallet in question 1
@Override
public boolean isValidRecipient () {
    String phoneNumber = getRecipient();
    if (phoneNumber == null) {
        return false;
    }
    if (phoneNumber.length() != 10) {
        return false;
    }
    if (phoneNumber.charAt(0) != '0') {
        return false;
    }
    for (int i = 0; i < phoneNumber.length(); i++) {
        if (!Character.isDigit(phoneNumber.charAt(i))) {
            return false;
        }
    }
    return true;
}

// GHS 0.05 for every 160 characters or part of 160
// for example 161 characters is 2 parts, so it costs GHS 0.10
@Override
public double getCost () {
    int parts = getMessage().length() / 160;
    if (getMessage().length() % 160 != 0) {
        parts++;
    }
    return parts * 0.05;
}

@Override
public String schedule (String dateTime) {
    return "SMS to " + getRecipient() + " scheduled for " + dateTime;
}

}
