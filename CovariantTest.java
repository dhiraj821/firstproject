class Shape {
Shape get() { return this; }
}
class Circle extends Shape {
Circle get() { return this; }
void render() { System.out.print("Circle-Render"); }
}
public class CovariantTest {
public static void main(String[] args) {
Shape s = new Circle();
s.get();
System.out.print("Success");
}
}