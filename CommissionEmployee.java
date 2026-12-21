// Name: ANEFO NASH
// Student ID: 22480962
// Question 3: Polymorphism (Staff Payroll)

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate; // a fraction, for example 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        // super.calculatePay() is the base salary kept in Employee
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}