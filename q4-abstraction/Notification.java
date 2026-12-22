//Nantogmah Mufida Maltiti
//22469559
//question 4
public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {

        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {

            return "Failed: Invalid recipient for "
                    + getChannel() + " notification.";
        }

        String preview = message;

        if (message.length() > 30) {

            preview = message.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + "\nRecipient: " + recipient
                + "\nMessage: " + preview
                + "\nCost: GHS " + String.format("%.2f", getCost());
    }
}