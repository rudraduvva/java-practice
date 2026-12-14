abstract class Shape {
    // Abstract method (no body)
    abstract double calculateArea();
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class Abstract {
    public static void main(String[] args) {
        // Using polymorphic references of the abstract class Shape
        Shape rectangle = new Rectangle(5, 4);
        Shape circle = new Circle(3);
        Shape triangle = new Triangle(6, 4);

        System.out.println("Area of Rectangle: " + rectangle.calculateArea());
        System.out.printf("Area of Circle: %.2f%n", circle.calculateArea());
        System.out.println("Area of Triangle: " + triangle.calculateArea());
    }
}
