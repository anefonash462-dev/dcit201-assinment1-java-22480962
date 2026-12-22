## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

(This needs Java 16 or newer, because `describe()` uses pattern matching with `instanceof`.)

### Output

```
--- Staff ---
S001 | Kwame Asare | Salaried | GHS 4500.00
S002 | Efua Owusu | Hourly | GHS 3800.00
S003 | Yaw Darko | Commission | GHS 4500.00
S004 | Abena Sarpong | Intern | GHS 1200.00

--- Total payroll ---
GHS 14000.00

--- Bonus for Kwame Asare ---
Default (10%): GHS 450.00
Custom (15%): GHS 675.00

--- describe() ---
Kwame Asare is on a fixed amount
Efua Owusu worked 180.0 hours
Yaw Darko sold GHS 50000.00
Abena Sarpong is on a fixed amount
```

### In your README

**Compile-time polymorphism**

The two calculateBonus() methods in Payroll are overloaded: same name,
different parameter lists (`calculateBonus(Employee e)` and
`calculateBonus(Employee e, double percent)`). The compiler looks at the
arguments in each call and decides which method to use before the
program runs.

**Run-time polymorphism**

calculatePay(), getRole() and toString() are overridden in the
subclasses. When the code calls `e.calculatePay()` or `e.getRole()` on
an Employee variable, Java decides which version to run while the
program is running, based on the real object that variable refers to.
This is used in `totalPayroll()`, in the loop in PayrollTest, and
inside Employee's toString().

**Why each employee prints the correct role even though the array type is Employee[]**

The array type only says what kind of reference each slot holds. Each
slot actually holds a Hourly, Commission or Intern object, and every
object knows its own class. When getRole() is called, the JVM checks
the real class of the object (dynamic dispatch) and runs that class's
version of the method, not Employee's. That is also why Employee's
toString() prints the right role and pay for every subclass: it calls
getRole() and calculatePay() instead of using the fields.

---
