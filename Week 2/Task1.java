// Single Inheritance 

package Workshop;

class Vehicle{
	void start() {
		System.out.print("This is vehicle");
	}
}
class car extends Vehicle{
	@Override
	void start() {
		System.out.print("Car Is Running");
	}
}
public class Task1 {
	public static void main(String[] args) {
		car c = new car();
		c.start();
	}
}
