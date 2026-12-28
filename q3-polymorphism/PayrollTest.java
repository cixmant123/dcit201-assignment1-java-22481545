// Name: Prince Adonu | Student ID: 22481545 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("John Doe", "E001", 3000),
            new HourlyEmployee("Jane Smith", "H001", 20, 170),
            new CommissionEmployee("Alice Johnson", "C001", 2000, 50000, 0.05),
            new Intern("Bob Brown", "I001")
        };
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total Payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));
        
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
