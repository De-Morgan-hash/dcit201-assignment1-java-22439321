// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3


public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kwame Mensah", "EMP-001", 4500.00),
            new Intern("Ama Osei", "INT-002"),
            new HourlyEmployee("Kofi Boateng", "HRL-003", 25.00, 175.00),
            new CommissionEmployee("Abena Owusu", "COM-004", 2000.00, 15000.00, 0.08)
        };

        System.out.printf("--- STAFF DIRECTORY ---\n");
        for (Employee e: staff) {
            System.out.printf("%s\n", e);
        }


        System.out.printf("\n--- PAYROLL SUMMARY ---\n");
        System.out.printf("Total Payroll: GHS %.2f\n", Payroll.totalPayroll(staff));


        Employee target = staff[3];
        System.out.printf("\n--- BONUS BREAKDOWN (%s) ---\n", target.getName());
        System.out.printf("Default Bonus (10%%): GHS %.2f\n", Payroll.calculateBonus(target));
        System.out.printf("Custom Bonus (15%%): GHS %.2f\n", Payroll.calculateBonus(target, 15.0));

        System.out.printf("\n--- EMPLOYEE DESCRIPTION ---\n");
        for (Employee e : staff) {
            System.out.printf("%s\n", Payroll.describe(e));
        }
    }
}