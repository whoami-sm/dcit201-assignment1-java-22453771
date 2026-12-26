public class Payroll {

// adds up the pay of every employee in the array
// each object works out its own pay because java calls the calculatePay() of its real type
public static double totalPayroll (Employee[] staff) {
    double total = 0;
    for (int i = 0; i < staff.length; i++) {
        total += staff[i].calculatePay();
    }
    return total;
}

// two methods with the same name but different parameters, this is overloading
// java picks which one to run when the code is compiled, by looking at the arguments
public static double calculateBonus (Employee e) {
    return e.calculatePay() * 0.10;
}

public static double calculateBonus (Employee e, double percent) {
    return e.calculatePay() * percent / 100;
}

// pattern matching with instanceof: if e is an HourlyEmployee, java also gives us h, which is e already treated as an HourlyEmployee
// so we can call getHoursWorked() without writing a cast ourselves
public static String describe (Employee e) {
    if (e instanceof HourlyEmployee h) {
        return e.getName() + " worked " + h.getHoursWorked() + " hours.";
    }
    else if (e instanceof CommissionEmployee c) {
        return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + " worth of goods.";
    }
    else {
        return e.getName() + " is on a fixed amount of GHS " + String.format("%.2f", e.calculatePay()) + ".";
    }
}

}
