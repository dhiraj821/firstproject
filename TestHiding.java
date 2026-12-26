class Super {
static void display() { System.out.print("Static-Super "); }
void print() { System.out.print("Instance-Super "); }
}
class Sub extends Super {
static void display() { System.out.print("Static-Sub "); }
void print() { System.out.print("Instance-Sub "); }
}
public class TestHiding {
public static void main(String[] args) {
Super obj = new Sub();
obj.display();
obj.print();
}
} 