// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3


public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double totalSalaryOfStaff = 0.0;

        for (Employee e : staff) {
            totalSalaryOfStaff += e.calculatePay();
        }

        return totalSalaryOfStaff;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return "%s worked %.2f hours.".formatted(h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return "%s made %.2f in sales".formatted(c.getName(), c.getSalesTotal());
        } else {
            return "%s is on a fixed amount.".formatted(e.getName());
        }
    }
}