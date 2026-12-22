//Nantogmah Mufida Maltiti
//22469559
//question 4
public class SmsNotification extends Notification
        implements Schedulable {

    public SmsNotification(String recipient, String message) {

        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {

        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {

        int length = getMessage().length();

        int numberOfParts = (int) Math.ceil(length / 160.0);

        return numberOfParts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {

        if (!isValidRecipient()) {
            return "Cannot schedule: Invalid phone number.";
        }

        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}