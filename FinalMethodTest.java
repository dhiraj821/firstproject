class Father {
final void policy() {
System.out.print("Strict-Policy ");
}
}
class Son extends Father {
// Attempting to declare:
// void policy() { System.out.print( "Relaxed-Policy "); }
}
public class FinalMethodTest {
public static void main(String[] args) {
Father f = new Son();
f.policy();
}
}