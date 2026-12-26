public class VipBus extends IntercityBus {
    private boolean hasWifi;


// VipBus extends IntercityBus, so super(...) here calls the IntercityBus constructor
public VipBus (String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
    super(registrationNumber, capacity, baseFare, company);
    this.hasWifi = hasWifi;
}

// super.calculateFare(km) is the IntercityBus fare, and a VIP bus charges 1.5 times that
@Override
public double calculateFare (double km) {
    return 1.5 * super.calculateFare(km);
}

// super.getDetails() already includes the company from IntercityBus, we add Wi-Fi to it
@Override
public String getDetails () {
    String wifi;
    if (hasWifi) {
        wifi = "Yes";
    }
    else {
        wifi = "No";
    }
    return super.getDetails() + " | Wi-Fi: " + wifi;
}

}
