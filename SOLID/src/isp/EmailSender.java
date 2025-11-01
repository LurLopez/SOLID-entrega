package isp;

public class EmailSender {
    public static void sendEmail(EmailReceivable c, String message) {
        System.out.println("Sending email to " + c.getEmail() + ": " + message);
    }
}
