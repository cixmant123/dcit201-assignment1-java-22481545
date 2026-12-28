// Name: Prince Adonu | Student ID: 22481545 | Question 3
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0); // Monthly salary is not applicable for hourly employees
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160){
        return hourlyRate * hoursWorked;
    }
    return 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
}

    @Override
    public String getRole() {
        return "Hourly";
    }
    
}
