public class Intern extends Employee {
    public static final double STIPEND = 1200.0;


// the stipend is passed to super as the monthly salary
// so the calculatePay() inherited from Employee already returns 1200 and we do not override it
public Intern (String name, String staffId) {
    super(name, staffId, STIPEND);
}

@Override
public String getRole () {
    return "Intern";
}

}
