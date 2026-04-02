// Adding SMS later? Just create a new class — no existing code changes needed
public class SmsNotificationService implements NotificationService {
  @Override
  public void sendNotification(String recipient, String message) {
    System.out.println("SMS sent to " + recipient + ": " + message);
  }
}