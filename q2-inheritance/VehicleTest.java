// Name: Prince Adonu | Student ID: 22481545 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24",15,3.00,"Madina-Legon"),
            new Taxi("GT-5678-24", 10.00,  true),
            new IntercityBus("AS-9012-24", 45, 20.00, "STC"),
            new VipBus("GW-3456-24", 30, 30.00, "VIP", true)
        };
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
     
}
