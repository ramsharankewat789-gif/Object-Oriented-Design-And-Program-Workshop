// Hybrid Inheritance 

package Workshop;


interface Flyable {
    void fly();
}

class Animals {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Bird implements Flyable {
	@Override 
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Eagle extends Animals implements Flyable {
	@Override 
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}


public class Task4 {
	public static void main(String[] args) {
        Eagle eagle = new Eagle();

        eagle.eat();
        eagle.fly();
    }

}
