// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    
    private List<Notification> notifications;

    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;

        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable schedulableItem = (Schedulable) n;
                System.out.println(schedulableItem.schedule(dateTime));
            }
        }
    }
}