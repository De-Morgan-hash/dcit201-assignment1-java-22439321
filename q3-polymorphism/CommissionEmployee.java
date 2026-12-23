// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commisionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commisionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commisionRate = commisionRate;
    }

    public double getSalesTotal() {
        return this.salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commisionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}