public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;


// an hourly employee has no monthly salary, so we pass 0 to the Employee constructor
public HourlyEmployee (String name, String staffId, double hourlyRate, double hoursWorked) {
    super(name, staffId, 0);
    this.hourlyRate = hourlyRate;
    this.hoursWorked = hoursWorked;
}

public double getHoursWorked () {
    return hoursWorked;
}

// the first 160 hours are paid at the normal rate, any hours after that are paid at 1.5 times the rate
@Override
public double calculatePay () {
    if (hoursWorked <= 160) {
        return hoursWorked * hourlyRate;
    }
    else {
        double extraHours = hoursWorked - 160;
        return 160 * hourlyRate + extraHours * hourlyRate * 1.5;
    }
}

@Override
public String getRole () {
    return "Hourly";
}

}
