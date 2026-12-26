// push notifications cannot be scheduled, so this class does not implement Schedulable
public class PushNotification extends Notification {


public PushNotification (String deviceToken, String message) {
    super(deviceToken, message);
}

@Override
public String getChannel () {
    return "Push";
}

// a valid device token starts with tok_ and is at least 12 characters long
@Override
public boolean isValidRecipient () {
    String token = getRecipient();
    if (token == null) {
        return false;
    }
    if (!token.startsWith("tok_")) {
        return false;
    }
    if (token.length() < 12) {
        return false;
    }
    return true;
}

// push notifications are free
@Override
public double getCost () {
    return 0.0;
}

}
