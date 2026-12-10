// Multilevel Inheritance

package Workshop;

class Person {
    void displayInfo() {
        System.out.println("Person information.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Role: Employee");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: Management");
    }
}

   

public class Task2 {
	 public static void main(String[] args) {
	        Manager manager = new Manager();

	        manager.displayInfo();
	        manager.displayRole();
	        manager.displayDepartment();
	    }
	}