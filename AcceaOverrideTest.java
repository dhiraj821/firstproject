class Base {
public void show() {
System.out.print("Base ");
}
}
class Derived extends Base {
void show() { // Line 7
System.out.print("Derived ");
}
}
public class AccessOverrideTest {
public static void main(String[] args) {
Base b = new Derived();
b.show();
}
}