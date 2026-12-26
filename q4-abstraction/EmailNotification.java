public class EmailNotification extends Notification implements Schedulable {


public EmailNotification (String emailAddress, String message) {
    super(emailAddress, message);
}

@Override
public String getChannel () {
    return "Email";
}

// a valid address has an @ and then a . somewhere after the @
@Override
public boolean isValidRecipient () {
    String email = getRecipient();
    if (email == null) {
        return false;
    }
    int atPosition = email.indexOf('@');
    if (atPosition == -1) {
        return false;
    }
    // indexOf('.', atPosition + 1) only searches the part after the @
    if (email.indexOf('.', atPosition + 1) == -1) {
        return false;
    }
    return true;
}

// email is free
@Override
public double getCost () {
    return 0.0;
}

@Override
public String schedule (String dateTime) {
    return "Email to " + getRecipient() + " scheduled for " + dateTime;
}

}
