class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    void close() {
        System.out.println("Institution Cleaned Up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location, String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College Created");
    }

    void close() {
        System.out.println("College Cleaned Up");
        super.close();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location, String university,
               int departments, String deptName, String hod) {
        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department Created");
    }

    void close() {
        System.out.println("Department Cleaned Up");
        super.close();
    }
}

class Main {
    public static void main(String[] args) {
        Department d1 = new Department(
            "ABC Institution", "Chennai", "Anna University",
            5, "Computer Science", "Dr. Kumar");

        System.out.println("\\nDepartment Details");
        System.out.println("Institution: " + d1.name);
        System.out.println("Location: " + d1.location);
        System.out.println("University: " + d1.university);
        System.out.println("Departments: " + d1.departments);
        System.out.println("Department: " + d1.deptName);
        System.out.println("HOD: " + d1.hod);

        System.out.println("\\nCleanup Process");
        d1.close();

        // Build order: Institution -> College -> Department.
        // Cleanup order: Department -> College -> Institution.
        // Cleanup is reversed because the child depends on its parent.
        // Java has no deterministic destructors; close() is explicit cleanup.
    }
}
