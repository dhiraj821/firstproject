interface Printable {
int CODE = 101;
void print();
}
public class TestInterface implements Printable {
public void print() {
// Line X:
System.out.print(CODE + " ");
}
public static void main(String[] args) {
TestInterface t = new TestInterface();
t.print();
System.out.print(Printable.CODE);
}
}