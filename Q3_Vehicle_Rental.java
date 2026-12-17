class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle Parameterized Constructor");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
        seats = 0;
        ac = false;
    }

    Car(String reg, String brand, double rent, int seats, boolean ac) {
        super(reg, brand, rent);
        System.out.println("Car Parameterized Constructor");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;
        if (ac) {
            total += total * 0.10;
        }
        return total;
    }

    void display() {
        super.display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Full Details");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);
        c1.display();

        System.out.println("\\nPlaceholder Entry");
        Car c2 = new Car();
        c2.display();

        System.out.println("\\nCopied Entry");
        Car c3 = new Car(c1);
        c3.display();

        System.out.println("\\nTotal Rent: " + c1.calculateRent(5));

        // When a Car is created, the Vehicle constructor runs first.
        // Java calls super() before executing the child constructor.
    }
}
