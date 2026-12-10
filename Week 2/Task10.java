package Workshop;

interface Swimable {
    void swim();
}

interface Flyable2 {
    void fly();
}

class Duck implements Swimable, Flyable {
    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class Task10 {
	    public static void main(String[] args) {
	        Duck duck = new Duck();

	        duck.swim();
	        duck.fly();
	    }
	}
