// Name: Afrane Osborn | ID: 22483938 | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        int dot = r.indexOf('.', at);
        return at > 0 && dot > at + 1 && dot < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime + " to " + getRecipient();
    }
}