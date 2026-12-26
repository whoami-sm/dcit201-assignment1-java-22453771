public class IntercityBus extends Vehicle {
    private String company;


public IntercityBus (String registrationNumber, int capacity, double baseFare, String company) {
    super(registrationNumber, capacity, baseFare);
    this.company = company;
}

public String getCompany () {
    return company;
}

// calculateFare() is not overridden here, so an intercity bus uses the normal Vehicle fare
@Override
public String getDetails () {
    return super.getDetails() + " | Company: " + company;
}

}
