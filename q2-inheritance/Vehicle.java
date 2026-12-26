public class Vehicle {
    // private final fields can only be set once, in the constructor, and only this class can see them
    private final String registrationNumber;
    private final int capacity;
    // protected so the subclasses can use baseFare in their own fares
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;


public Vehicle (String registrationNumber, int capacity, double baseFare) {
    this.registrationNumber = registrationNumber;
    this.capacity = capacity;
    this.baseFare = baseFare;
}

// final means no subclass is allowed to override this method
public final String getRegistrationNumber () {
    return registrationNumber;
}

public int getCapacity () {
    return capacity;
}

// the normal fare for any vehicle
public double calculateFare (double km) {
    return baseFare + RATE_PER_KM * km;
}

public String getDetails () {
    return "Reg: " + registrationNumber + " | Capacity: " + capacity;
}

}
