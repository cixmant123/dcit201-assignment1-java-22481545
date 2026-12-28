 // Name: Prince Adonu | Student ID: 22481545 | Question 2
public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare , boolean airConditioned) {
        super(reg, 4 , baseFare); // Assuming a taxi has a capacity of 4 passengers
        this.airConditioned = airConditioned;
       
    }
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.2;
        }
        return fare;
    }
    @Override 
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + (airConditioned ? "Yes" : "No");
    }
    
}
