// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 2

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-44", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-25", 4, 10.0, true),
            new IntercityBus("GT-9012-24", 45, 50.0, "STC"),
            new VipBus("GE-3456-26", 35, 80.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 10km Fare: GHS %.2f\n",v.getDetails(), v.calculateFare(10));
        }
    }
}