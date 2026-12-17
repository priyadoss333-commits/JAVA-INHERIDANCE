class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary,
            double bonusPercentage, int teamSize) {
        super(id, name, salary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100);
    }

    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Arun", 30000, 20, 5);
        Manager m2 = new Manager();

        System.out.println("Manager 1 Details");
        m1.display();

        System.out.println("\\nManager 2 Details");
        m2.display();
    }
}
