public class NotificationTest {

public static void main (String[] args) {

    NotificationService service = new NotificationService();

    // one of each type
    service.add(new SmsNotification("0241234567", "Exam timetable is now out."));
    service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your course registration for the second semester has been confirmed."));
    service.add(new PushNotification("tok_8f3a91bc2d", "Library closes at 10pm today."));

    // one SMS longer than 160 characters
    service.add(new SmsNotification("0509876543", "Reminder: the DCIT 201 assignment is due on Friday at 11:59pm. Submit your GitHub repository link on the portal and make sure your README explains every question clearly."));

    // ones with invalid recipients
    service.add(new SmsNotification("12345", "This should not be sent."));
    service.add(new EmailNotification("kofi.boateng.com", "This should not be sent either."));

    System.out.println("Sending all notifications");
    double totalCost = service.sendAll();

    System.out.println();
    System.out.println("Total cost: GHS " + String.format("%.2f", totalCost));

    System.out.println();
    System.out.println("Scheduling all notifications");
    service.scheduleAll("2027-01-15 08:00");
}

}
