package Workshop;

abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    @Override
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class Task8 {
    public static void main(String[] args) {
        WashingMachine machine = new WashingMachine();

        machine.turnOn();
        machine.operate();
    }
}