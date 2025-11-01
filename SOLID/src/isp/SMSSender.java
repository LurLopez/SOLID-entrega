package isp;

public class SMSSender {
    public static void sendSMS(SMSReceivable c, String message) {
        System.out.println("Sending SMS to " + c.getTelephone() + ": " + message);
    }
}
