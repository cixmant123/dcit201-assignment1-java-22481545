// Name: Prince Adonu | Student ID: 22481545 | Question 2
public class Vehicle {
        public static final double RATE_PER_KM = 1.50; // Rate per kilometer
        private final String registrationNumber;
        private final int capacity;
        protected double baseFare;

        public Vehicle(String registrationNumber, int capacity, double baseFare) {
            this.registrationNumber = registrationNumber;
            this.capacity = capacity;
            this.baseFare = baseFare; // Default base fare
        }
        public final String getRegistrationNumber() {
            return registrationNumber;
        }
        public int getCapacity() {
            return capacity;
        }
        public double calculateFare(double km) {
            return baseFare + km * RATE_PER_KM;
        }
        public String getDetails() {
            return "Reg: " + registrationNumber + " | Capacity: " + capacity;
        }
    }
  

