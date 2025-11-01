package isp;

public class Main {
    public static void main(String[] args) {
        GmailAccount gmailUser = new GmailAccount("Lur", "lur@gmail.comE");

       
        EmailSender.sendEmail(gmailUser, "mezua");
        
       
    }
}

