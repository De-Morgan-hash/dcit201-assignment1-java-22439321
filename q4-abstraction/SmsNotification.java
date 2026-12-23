// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null || recipient.length() != 10 || recipient.charAt(0) != '0') return false;

        return true;
    }

    @Override
    public double getCost() {
        if (getMessage() == null) {
            System.err.println("Message error");
            return 0.0;
        }
        
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
                return "Cannot schedule: Invalid recipient";
        }

        return "SMS scheduled for " + getRecipient() + " at " + dateTime;
    }
}
