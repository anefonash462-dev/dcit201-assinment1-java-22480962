// Name: ANEFO NASH
// Student ID: 22480962
// Question 3: Polymorphism (Staff Payroll) - test program

public class PayrollTest {

    public static void main(String[] args) {
        // One of each type, all stored as the parent type Employee.
        Employee[] staff = {
            new Employee("Kwame Asare", "S001", 4500.00),
            new HourlyEmployee("Efua Owusu", "S002", 20.00, 180),
            new CommissionEmployee("Yaw Darko", "S003", 2000.00, 50000.00, 0.05),
            new Intern("Abena Sarpong", "S004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- describe() ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}