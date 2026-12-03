package Workshop;
import java.util.Scanner;
	public class Rectangle {

	    double width;
	    double height;

	    public Rectangle(double width, double height) {
	        this.width = width;
	        this.height = height;
	    }

	    @Override
	    public String toString() {
	        return "Rectangle Width: " + width +
	               ", Rectangle Height: " + height;
	    }

	    public static void main(String[] args) {

	        Rectangle rectangle1 = new Rectangle(10.5, 5.5);

	        System.out.println(rectangle1);
	    }
	}