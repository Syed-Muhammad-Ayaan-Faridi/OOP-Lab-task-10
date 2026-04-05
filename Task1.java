abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract double getSalePrice();
}

class Car extends Vehicle {
    private double basePrice;

    public Car(String make, String model, int year, double basePrice) {
        super(make, model, year);
        this.basePrice = basePrice;
    }

    @Override
    public double getSalePrice() {
        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - year;

        double coefficient;
        if (age < 3) {
            coefficient = 1.2;
        } else if (age <= 10) {
            coefficient = 0.9;
        } else {
            coefficient = 0.5;
        }

        return basePrice * coefficient;
    }
}

class Truck extends Vehicle {
    private double basePrice;
    private double weightCapacity;

    public Truck(String make, String model, int year, double basePrice, double weightCapacity) {
        super(make, model, year);
        this.basePrice = basePrice;
        this.weightCapacity = weightCapacity;
    }

    @Override
    public double getSalePrice() {
        double premium;

        if (weightCapacity < 2) {
            premium = 5000;
        } else if (weightCapacity <= 5) {
            premium = 10000;
        } else {
            premium = 20000;
        }

        return basePrice + premium;
    }
}

public class Task1 {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", "Corolla", 2025, 20000);
        Vehicle truck = new Truck("Volvo", "FH", 2018, 50000, 6);

        System.out.println("Car Sale Price: " + car.getSalePrice());
        System.out.println("Truck Sale Price: " + truck.getSalePrice());
    }
}
