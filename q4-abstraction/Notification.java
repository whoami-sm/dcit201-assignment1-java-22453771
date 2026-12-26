// abstract means no one can create a plain Notification, only one of its subclasses
public abstract class Notification {
    private final String recipient;
    private final String message;


public Notification (String recipient, String message) {
    this.recipient = recipient;
    this.message = message;
}

public String getRecipient () {
    return recipient;
}

public String getMessage () {
    return message;
}

// abstract methods have no body, every subclass must write its own version
public abstract String getChannel ();

public abstract boolean isValidRecipient ();

public abstract double getCost ();

// final so no subclass can change how sending works
// send() only uses the abstract methods, so it works for every channel without knowing how each one works
public final String send () {
    if (!isValidRecipient()) {
        return "Failed: " + getChannel() + " to " + recipient + " was not sent because the recipient is invalid.";
    }

    // show only the first 30 characters of the message, and add ... if it is longer than that
    String preview;
    if (message.length() > 30) {
        preview = message.substring(0, 30) + "...";
    }
    else {
        preview = message;
    }

    return "Sent " + getChannel() + " to " + recipient + ": " + preview + " Cost: GHS " + String.format("%.2f", getCost());
}

}
