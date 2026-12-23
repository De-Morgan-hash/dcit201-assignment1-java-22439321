// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123455", "Your class starts at 10 AM."));

        String longSms = "This is a long SMS message designed to exceed the exceed the one hundred and sixty character limit so we can verify that the cost calculation charges for two separate segments properly.";
        service.add(new SmsNotification("0501234567", longSms));

        service.add(new EmailNotification("student@ug.edu.gh", "Your assignment submission was received."));

        service.add(new PushNotification("tok_abcdef123456", "New lecture notes uploaded."));

        service.add(new SmsNotification("12345", "This message has an invalid Recipient."));

        System.out.println("--- SENDING NOTIFICATIONS ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f\n", totalCost);

        System.out.printf("\n --- SCHEDULING NOTIFICATIONS ---\n");
        service.scheduleAll("2026-12-25 09:00");
    }
}