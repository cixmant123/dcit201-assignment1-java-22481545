// Name: Prince Adonu | Student ID: 22481545 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        
    service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
    service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready. Please check the portal."));
    service.add(new PushNotification("tok_abc12345","Library closes at 8pm."));
    service.add(new SmsNotification("12345", "This one has a bad number."));
    service.add(new SmsNotification("0207654321","Reminder, ".repeat(20)));

    double total = service.sendAll();
    System.out.println("Total cost : GHS " + String.format("%.2f", total));

    service.scheduleAll("2027-01-05 09:00");
    }

}
