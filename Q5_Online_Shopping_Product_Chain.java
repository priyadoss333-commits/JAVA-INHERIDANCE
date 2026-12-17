class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    double finalPrice() {
        // Product provides the original price.
        // ElectronicProduct adds 18% GST.
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths,
               String brand, int ram, int storage, int battery,
               double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    double finalPrice() {
        // Product returns the original price.
        // ElectronicProduct adds GST.
        // Smartphone subtracts the exchange discount.
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyMonths + " Months");
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

class Main {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone(
            101, "Samsung Galaxy", 30000, 12,
            "Samsung", 8, 128, 5000, 2000);
        s1.display();
    }
}
