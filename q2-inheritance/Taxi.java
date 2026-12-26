public class Taxi extends Vehicle {
    private boolean airConditioned;


// a taxi always carries 4 passengers, so capacity is not a parameter, we pass 4 to super ourselves
public Taxi (String reg, double baseFare, boolean airConditioned) {
    super(reg, 4, baseFare);
    this.airConditioned = airConditioned;
}

// start from the normal Vehicle fare, then add 20% if the taxi has A/C
@Override
public double calculateFare (double km) {
    double fare = super.calculateFare(km);
    if (airConditioned) {
        fare = fare * 1.20;
    }
    return fare;
}

@Override
public String getDetails () {
    String ac;
    if (airConditioned) {
        ac = "Yes";
    }
    else {
        ac = "No";
    }
    return super.getDetails() + " | A/C: " + ac;
}

}
