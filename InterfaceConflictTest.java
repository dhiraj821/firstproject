interface Alpha {
default void display() { System.out.print("Alpha "); }
}
interface Beta {
default void display() { System.out.print("Beta "); }
}
class Combined implements Alpha, Beta {
public void display() {
Alpha.super.display();
System.out.print("Combined ");
}
}
public class InterfaceConflictTest {
public static void main(String[] args) {
new Combined().display();
}
}