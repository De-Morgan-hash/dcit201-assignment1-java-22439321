// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 2

public class Trotro extends Vehicle {

    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override 
    public double calculateFare(double km) {
        return this.baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return "%s | Route : %s".formatted(super.getDetails(), this.route);
    }
}