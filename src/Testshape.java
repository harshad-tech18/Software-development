

// Abstract class
abstract class Shape {
    abstract void area();   // abstract method
}

// Circle subclass
class Circle extends Shape {

    double radius = 5;

    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

// Rectangle subclass
class Rectangle extends Shape {

    int length = 10;
    int width = 5;

    void area() {
        int result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}

// Main class
public class Testshape {

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.area();
        r.area();
    }
}
