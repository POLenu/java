abstract class Transport {
    String vid;     // vehicleId
    String op;      // operatorName
    double bf;      // baseFare

    Transport(String v, String o, double b) {
        vid = v;
        op = o;
        bf = b;
    }

    double calculateFare(double km) {
        return bf * km;
        // Alternate: could use BigDecimal for monetary precision
    }

    abstract String type();   // for runtime identification
}

class Bus extends Transport {
    int cap;        // passengerCapacity
    double phs;     // peakHourSurcharge

    Bus(String v, String o, double b, int c, double p) {
        super(v, o, b);
        cap = c;
        phs = p;
    }

    double calculateFare(double km, boolean peak) {
        double amt = bf * km;
        return peak ? amt + phs : amt;
        // Alternate: Method overloading avoided in CP-style solutions
    }

    @Override
    String type() {
        return "Bus";
    }
}

class Metro extends Transport {
    int stp;    // numberOfStops

    Metro(String v, String o, double b, int s) {
        super(v, o, b);
        stp = s;
    }

    @Override
    double calculateFare(double km) {
        return bf * km * 0.9;   // flat 10% discount
        // Alternate: discount constant could be configurable
    }

    @Override
    String type() {
        return "Metro";
    }
}

class ElectricCab extends Transport {
    double eco;    // ecotax

    ElectricCab(String v, String o, double b, double e) {
        super(v, o, b);
        eco = e;
    }

    @Override
    double calculateFare(double km) {
        return (bf * km) + eco;
        // Alternate: eco tax could scale with distance
    }

    @Override
    String type() {
        return "ElectricCab";
    }
}

public class SmartCityTMS {
    public static void main(String[] args) {

        double dist = 20;
        boolean pk = true;

        Transport[] tms = {
            new Bus("B101", "CityBus", 5.0, 50, 15),
            new Bus("B102", "RapidBus", 6.0, 45, 20),

            new Metro("M201", "UrbanMetro", 4.0, 18),
            new Metro("M202", "GreenLine", 4.5, 22),

            new ElectricCab("E301", "EcoRide", 8.0, 10),
            new ElectricCab("E302", "VoltCab", 7.5, 12)
        };

        for (Transport t : tms) {
            double fare;

            if (t instanceof Bus) {
                fare = ((Bus) t).calculateFare(dist, pk);
            } else {
                fare = t.calculateFare(dist);
            }

            System.out.println(
                "ID: " + t.vid +
                " | Operator: " + t.op +
                " | Type: " + t.type() +
                " | Fare: ₹" + fare
            );
        }

        // Alternate: Could use ArrayList + streams for iteration
    }
}
