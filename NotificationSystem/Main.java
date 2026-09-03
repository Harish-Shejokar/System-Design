package NotificationSystem;


enum NotificationType {
    SMS, EMAIL;
}

interface NotificationStrategy {
    void sendNotification(NotificationPayload payload);
}

class NotificationPayload {
    String recipient;
    String message;

    public NotificationPayload(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}


class EmailNotification implements NotificationStrategy {
    public void sendNotification(NotificationPayload payload) {
        //some dedicated function whose work to just send Email only - by managing - modifying payload etc
        System.out.println("Email Sent Successfully..");
    }
}

class SMSNotification implements NotificationStrategy {
    public void sendNotification(NotificationPayload payload) {
        //some dedicated function whose work to just send SMS only - by managing - modifying payload etc
        System.out.println("SMS Sent Successfully..");
    }
}

class NotificationFactory {
    public static NotificationStrategy createStrategy(NotificationType type) {
        switch (type) {
            case EMAIL:
                return new EmailNotification();
            case SMS:
                return new SMSNotification();
            default:
                throw new IllegalArgumentException("Enter valid NotificaitonType..");
        }
    }
}

class NotificationSender {    
    public void send(NotificationPayload payload, NotificationType type) {
        NotificationStrategy strategy = NotificationFactory.createStrategy(type);
        strategy.sendNotification(payload);
    }
}


public class Main {
    public static void main(String[] args) {
        NotificationPayload payload = new NotificationPayload("user@gmail.com", "hey how u doin...");
        NotificationSender sender = new NotificationSender();
        sender.send(payload, NotificationType.EMAIL);
    }
}