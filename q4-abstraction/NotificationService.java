//Nantogmah Mufida Maltiti
//22469559
//question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {

        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {

        notifications.add(notification);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());


            if (notification.isValidRecipient()) {

                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule all valid schedulable notifications
    public void scheduleAll(String dateTime) {

        System.out.println("\nSCHEDULED NOTIFICATIONS ");

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable) {

                if (notification.isValidRecipient()) {

                    Schedulable schedulable =
                            (Schedulable) notification;

                    System.out.println(
                            schedulable.schedule(dateTime));
                }
            }
        }
    }
}