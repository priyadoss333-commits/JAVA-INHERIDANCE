abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(10, 6),
            new Triangle(8, 5)
        };

        double largestArea = 0;
        Shape largestShape = null;

        for (Shape s : shapes) {
            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largestArea) {
                largestArea = s.area();
                largestShape = s;
            }
        }

        System.out.println("\\nLargest Shape: " + largestShape.name);
        System.out.println("Largest Area: " + largestArea);
    }
}

// Shape is abstract because it does not represent a specific shape
// with a meaningful area.

