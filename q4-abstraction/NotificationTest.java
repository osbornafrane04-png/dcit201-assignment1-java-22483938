// Name: Afrane Osborn | ID: 22483938 | Question 4: Abstraction Test

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(200);
        service.add(new SmsNotification("0241234567", "Exams start next Monday."));
        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("aosborn@st.ug.edu.gh", "Lab 3 slides are ready."));
        service.add(new PushNotification("tok_device_998877", "New DCIT 201 announcement."));
        service.add(new EmailNotification("invalid-email", "Should fail."));

        double total = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 08:00");
    }
}