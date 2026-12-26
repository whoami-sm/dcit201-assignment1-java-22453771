import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    // the list holds the general type Notification, so it can store every kind of notification
    private List<Notification> notifications = new ArrayList<>();


public void add (Notification notification) {
    notifications.add(notification);
}

// sends every notification, prints each result and returns the total cost of the valid ones
public double sendAll () {
    double totalCost = 0;
    for (int i = 0; i < notifications.size(); i++) {
        Notification notification = notifications.get(i);
        System.out.println(notification.send());
        if (notification.isValidRecipient()) {
            totalCost += notification.getCost();
        }
    }
    return totalCost;
}

// schedules only the notifications that are valid and can be scheduled
// instanceof Schedulable s checks the type and gives us s to call schedule() on
public void scheduleAll (String dateTime) {
    for (int i = 0; i < notifications.size(); i++) {
        Notification notification = notifications.get(i);
        if (notification.isValidRecipient() && notification instanceof Schedulable s) {
            System.out.println(s.schedule(dateTime));
        }
    }
}

}
