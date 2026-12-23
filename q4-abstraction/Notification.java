// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 4

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return this.recipient;
    }

    public String getMessage() {
        return this.message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {
            return "Invalid Recipient";
        }

        if (getMessage() == null || getMessage() == "") return null;

        String preview = getMessage().length() > 30 ? getMessage().substring(0, 30) + "..." : getMessage();

        return "%s \n %s \n [%s] \n %.2f".formatted(this.getChannel(), this.getRecipient(), preview, this.getCost());
   }
}
