// Name: Afrane Osborn | ID: 22483938 | Question 2: Inheritance Test

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4411-23", 10.0, true),
            new IntercityBus("GT-8820-25", 45, 25.0, "STC"),
            new VipBus("GE-9001-26", 38, 40.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20));
        }
    }
}

