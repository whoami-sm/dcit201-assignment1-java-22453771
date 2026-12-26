public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;


public Employee (String name, String staffId, double monthlySalary) {
    this.name = name;
    this.staffId = staffId;
    this.monthlySalary = monthlySalary;
}

public String getName () {
    return name;
}

public String getStaffId () {
    return staffId;
}

// a salaried employee is paid the monthly salary, subclasses override this with their own pay
public double calculatePay () {
    return monthlySalary;
}

public String getRole () {
    return "Salaried";
}

// we call getRole() and calculatePay() instead of using the fields
// so that java runs the subclass version of each method and every employee shows its own role and pay
@Override
public String toString () {
    return "Staff ID: " + staffId + ", Name: " + name + ", Role: " + getRole() + ", Pay: GHS " + String.format("%.2f", calculatePay());
}

}
