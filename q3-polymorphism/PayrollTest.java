public class PayrollTest {

public static void main (String[] args) {

    // one of each type of employee, all stored in an Employee array
    Employee[] staff = {
        new Employee("Ama Mensah", "E001", 4000.00),
        new HourlyEmployee("Kofi Boateng", "E002", 20.00, 180),
        new CommissionEmployee("Akosua Owusu", "E003", 2000.00, 15000.00, 0.05),
        new Intern("Yaw Asante", "E004")
    };

    // printing each employee, println calls toString() for us
    System.out.println("Staff");
    for (int i = 0; i < staff.length; i++) {
        System.out.println(staff[i]);
    }

    System.out.println();
    System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

    // both versions of the bonus for one employee
    System.out.println();
    System.out.println("Bonus for " + staff[0].getName());
    System.out.println("Default bonus of 10%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
    System.out.println("Bonus of 15%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

    // describe() for every employee
    System.out.println();
    System.out.println("Descriptions");
    for (int i = 0; i < staff.length; i++) {
        System.out.println(Payroll.describe(staff[i]));
    }
}

}
