class A {
A() { System.out.print("A-NoArg "); }
A(int x) { System.out.print("A-Int "); }
}
class B extends A {
B() {
this(5);
System.out.print("B-NoArg ");
}
B(int y) {
System.out.print("B-Int ");
}
}
public class TestConstructor {
public static void main(String[] args) {
B obj = new B();
}
}