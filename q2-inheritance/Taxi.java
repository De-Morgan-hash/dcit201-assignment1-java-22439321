// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 2

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String registrationNumber, int capacity, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        if (this.airConditioned) {
            return super.calculateFare(km) * 1.20;
        }

        return super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return "%s | A/C: %b".formatted(super.getDetails(), this.airConditioned);
    }
}