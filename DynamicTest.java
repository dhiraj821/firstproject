class BasePoly {
BasePoly() {
printName();
}
void printName() {
System.out.print("Base ");
}
}
class SubPoly extends BasePoly {
String name = "Derived";
void printName() {
System.out.print(name + " ");
}
}
public class DynamicTest {
public static void main(String[] args) {
new SubPoly();
}
}