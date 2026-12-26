class Vehicle {
protected void start() {
System.out.print("Vehicle-Starting ");
}
}
class Car extends Vehicle {
public void start() {
System.out.print("Car-Starting ");
}
}
public class VisibilityTest {
public static void main(String[] args) {
Vehicle v = new Car();
v.start();
}
}