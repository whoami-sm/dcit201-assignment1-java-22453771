public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;


// the base salary is stored by Employee as the monthly salary
public CommissionEmployee (String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
    super(name, staffId, baseSalary);
    this.salesTotal = salesTotal;
    this.commissionRate = commissionRate;
}

public double getSalesTotal () {
    return salesTotal;
}

// super.calculatePay() gives the base salary, then we add the commission on the sales
@Override
public double calculatePay () {
    return super.calculatePay() + salesTotal * commissionRate;
}

@Override
public String getRole () {
    return "Commission";
}

}
