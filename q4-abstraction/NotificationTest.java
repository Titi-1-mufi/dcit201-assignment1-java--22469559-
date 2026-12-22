//Nantogmah Mufida Maltiti
//22469559
//question 4
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your lecture starts at 9 AM."
        );

        Notification longSms = new SmsNotification(
                "0201234567",
                "This is a very important university announcement. "
                        + "Students are reminded to attend their lectures "
                        + "regularly and complete all assignments before "
                        + "the submission deadline. Please check your "
                        + "student portal for more information."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is now available."
        );

        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This message has an invalid phone number."
        );

        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println(" SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();

        System.out.println("\n TOTAL NOTIFICATION COST");

        System.out.println("Total Cost: GHS "
                + String.format("%.2f", totalCost));

        service.scheduleAll("2026-12-23 09:00");

    }
}