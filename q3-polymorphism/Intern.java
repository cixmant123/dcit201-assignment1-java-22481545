// Name: Prince Adonu | Student ID: 22481545 | Question 3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // Monthly salary is not applicable for interns
    
    }

    @Override
    public String getRole() {
        return "Intern";
    }
    
}
