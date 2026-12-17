//Nantogmah Mufida Maltit
//22469559
//question 2

public class Vehicle {
    private final String registrationNumber;
    private int capacity;
    protected final double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber,int capacity, double baseFare ) {
        this.registrationNumber = registrationNumber;
        this.baseFare = baseFare;
        this.capacity = capacity;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;

    }

    public String getDetails() {
        return "Reg:" + registrationNumber + "|" + "Capacity:" + capacity;
    }
}
