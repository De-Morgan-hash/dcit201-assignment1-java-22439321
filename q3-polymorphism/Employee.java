// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3


public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return this.name;
    }

    public String getStaffId() {
        return this.staffId;
    }

    public double calculatePay() {
        return this.monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return "%s | %s | %s | %.2f".formatted(this.getStaffId(), this.getName(), this.getRole(), this.calculatePay());
    }
}