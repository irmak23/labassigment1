package dip.good_practice;

public class MailService implements MessageService {
    @Override
    public void send(String msg) {
        System.out.println("Gmail: " + msg);
    }
}
