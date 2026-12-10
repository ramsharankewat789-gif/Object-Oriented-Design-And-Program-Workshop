// Hierarchical Inheritance 

package Workshop;

class Animal {
    void sound() {
        System.out.println("Animal makes sound.");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

   
public class Task3 {
	 public static void main(String[] args) {
	        Dog dog = new Dog();
	        Cat cat = new Cat();

	        dog.sound();
	        cat.sound();
	    }
	}

