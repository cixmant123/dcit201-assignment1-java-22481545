// Name: Prince Adonu | Student ID: 22481545 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e: staff) {
            total += e.calculatePay();
        }
        return total;
    }
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }
    public static double calculateBonus(Employee e, double percentage) {
        return e.calculatePay() * (percentage / 100);
    }
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        }
        return e.getName() + " is an employee with a fixed salary.";
    }
}
