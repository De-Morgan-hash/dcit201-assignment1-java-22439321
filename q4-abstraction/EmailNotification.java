// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
         super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) return false;
        if (!recipient.contains("@") || !recipient.contains(".")) return false;

        return true;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule email: Invalid recipient";
        }

        return "Email scheduled for " + getRecipient() + " at " + dateTime;
    }
}
