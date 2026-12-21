// Name: ANEFO NASH
// Student ID: 22480962
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object works out its own pay
        }
        return total;
    }

    // Overloaded: same name, different parameter lists.
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10); // default is 10% of pay
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // Pattern matching: the type test and the cast are done in one step.
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}