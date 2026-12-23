// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3


public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return this.hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (this.hoursWorked <= 160) {
            return this.hoursWorked * this.hourlyRate;
        } else {
            double regularPay = 160 * this.hourlyRate;
            double overtimeHours = this.hoursWorked - 160;
            double overtimePay = overtimeHours * (this.hourlyRate * 1.5);
            return regularPay + overtimePay;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}