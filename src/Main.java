public class Main {
    public static void main(String[] args) {
        NotificationService emailService = new NotificationService(new EmailNotification());
        emailService.notify("Hello by email");

        NotificationService smsService = new NotificationService(new SmsNotification());
        smsService.notify("Hello by SMS");

        NotificationService pushService = new NotificationService(new PushNotification());
        pushService.notify("Hello by push");
    }
}
