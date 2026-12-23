// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 2

public class Vehicle {

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public double calculateFare(double km) {
        return this.baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Registration num: %s | Capacity: %d".formatted(this.registrationNumber, this.capacity);
    }
}
