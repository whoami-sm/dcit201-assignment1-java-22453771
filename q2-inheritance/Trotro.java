public class Trotro extends Vehicle {
    private String route;


public Trotro (String registrationNumber, int capacity, double baseFare, String route) {
    // super(...) sends the first three values to the Vehicle constructor to store
    super(registrationNumber, capacity, baseFare);
    this.route = route;
}

// a trotro charges 0.80 per km instead of the normal RATE_PER_KM
@Override
public double calculateFare (double km) {
    return baseFare + 0.80 * km;
}

// super.getDetails() gives "Reg: ... | Capacity: ..." and we add the route to the end of it
@Override
public String getDetails () {
    return super.getDetails() + " | Route: " + route;
}

}
