// Name: ANEFO NASH
// Student ID: 22480962
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND); // the stipend is passed to super
    }

    // calculatePay() is not overridden: Employee already returns the stipend.

    @Override
    public String getRole() {
        return "Intern";
    }
}