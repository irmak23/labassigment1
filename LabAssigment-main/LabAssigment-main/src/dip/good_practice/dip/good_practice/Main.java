package dip.good_practice;
public class Main {
    public static void main(String[] args) {
        MessageService service = new MailService();
        Notific app = new Notific(service);

        app.notify("Hello");
    }
}