package decorator;

public class DecoratorTest {

    public static void main(String[] args) {

        Notifier notifier = new EmailNotifier();

        System.out.println("Email Only");
        notifier.send("Server Started");

        System.out.println();

        System.out.println("Email + SMS");
        Notifier smsNotifier = new SMSNotifierDecorator(new EmailNotifier());
        smsNotifier.send("Server Started");

        System.out.println();

        System.out.println("Email + SMS + Slack");
        Notifier fullNotifier =
                new SlackNotifierDecorator(
                        new SMSNotifierDecorator(
                                new EmailNotifier()));

        fullNotifier.send("Server Started");
    }

}