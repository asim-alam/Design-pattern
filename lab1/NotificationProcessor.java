public class NotificationProcessor {
    public NotificationService getNotificationService(String type) {
        if (type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        } else {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
