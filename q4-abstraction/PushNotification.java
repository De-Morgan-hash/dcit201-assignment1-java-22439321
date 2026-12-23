// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

public class PushNotification extends Notification {

        public PushNotification(String recipient, String message) {
         super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();

        if (recipient == null) return false;
        if (recipient.length() < 12) return false;
        if (!recipient.startsWith("tok_")) return false;

        return true;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}