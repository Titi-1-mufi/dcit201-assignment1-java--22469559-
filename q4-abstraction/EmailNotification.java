//Nantogmah Mufida Maltiti
//22469559
//question 4
public class EmailNotification extends Notification
        implements Schedulable {

    public EmailNotification(String recipient, String message) {

        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        int atPosition = email.indexOf("@");

        int dotPosition = email.indexOf(".", atPosition + 1);

        return atPosition > 0
                && dotPosition > atPosition + 1
                && dotPosition < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {

        if (!isValidRecipient()) {
            return "Cannot schedule: Invalid email address.";
        }

        return "Email scheduled for " + dateTime
                + " to " + getRecipient();
    }
}