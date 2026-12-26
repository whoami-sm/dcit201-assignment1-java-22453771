public class VehicleTest {

public static void main (String[] args) {

    // one of each vehicle type, all stored in a Vehicle array
    // this works because every subclass is also a Vehicle
    Vehicle[] vehicles = {
        new Vehicle("GR-1234-24", 15, 5.00),
        new Trotro("GR-5678-23", 18, 3.00, "Madina to Accra Central"),
        new Taxi("GT-2468-22", 10.00, true),
        new IntercityBus("AS-9012-24", 50, 20.00, "STC"),
        new VipBus("GW-3456-23", 45, 25.00, "VIP Jeoun", true)
    };

    // for each vehicle, print its details and its fare for a 20 km trip
    // java calls the right getDetails() and calculateFare() for each type of vehicle
    for (int i = 0; i < vehicles.length; i++) {
        System.out.println(vehicles[i].getDetails());
        System.out.println("Fare for 20 km: GHS " + String.format("%.2f", vehicles[i].calculateFare(20)));
        System.out.println();
    }
}

}
