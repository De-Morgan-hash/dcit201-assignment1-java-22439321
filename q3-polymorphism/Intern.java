// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321
// QUESTION 3


public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}