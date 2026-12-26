interface ElectricVehicle {
    void status();

    void recharge();
}

interface GasVehicle {
    void status();

    void refuel();
}

class HybridCar implements ElectricVehicle, GasVehicle {
    @Override
    public void status() {
        System.out.println("Hybrid Car Status:");
        System.out.println("Electric system and Gas system are operational.");
    }
    @Override
    public void recharge() {
        System.out.println("Battery is being recharged.");
    }
    @Override
    public void refuel() {
        System.out.println("Fuel tank is being refilled.");
    }
    public void drive() {
        System.out.println("Hybrid Car is driving.");
    }
}
public class oopslab {
    public static void main(String[] args) {
        HybridCar car = new HybridCar();
        car.status();
        car.recharge();
        car.refuel();
        car.drive();
    }
}