class Parent {
int x = 10;
void show() { System.out.print("P" + x + " "); }
}
class Child extends Parent {
int x = 20;
void show() { System.out.print("C" + x + " "); }
}
public class Test {
public static void main(String[] args) {
Parent p = new Child();
System.out.print(p.x + " ");
p.show();
}
}