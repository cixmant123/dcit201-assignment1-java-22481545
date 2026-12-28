// Name: Prince Adonu | Student ID: 22481545 | Question 3
public class Employee {
   private String name;
   private String staffId;
   private double monthSalary;

   public Employee(String var1, String var2, double var3) {
      this.name = var1;
      this.staffId = var2;
      this.monthSalary = var3;
   }

   public String getName() {
      return this.name;
   }

   public String getStaffId() {
      return this.staffId;
   }

   public double calculatePay() {
      return this.monthSalary;
   }

   public String getRole() {
      return "Salaried";
   }
   @Override
   public String toString() {
      return staffId + " | " + name + " | " + getRole() + " | GHS " + String.format("%.2f", calculatePay());
   }
}

