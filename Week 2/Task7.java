package Workshop;

abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius = 5;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length = 10;
    double width = 5;

    @Override
    double area() {
        return length * width;
    }
}

public class Task7 {
	  public static void main(String[] args) {
	        Circle circle = new Circle();
	        Rectangle rectangle = new Rectangle();

	        System.out.println("Circle Area: " + circle.area());
	        System.out.println("Rectangle Area: " + rectangle.area());
	    }
}
