package Decorator;

public class Runing {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();
        notifier = new SmsNotifier(notifier);
        notifier = new PushNotifier(notifier);

        notifier.send("Hello Rashi");
    }
}
