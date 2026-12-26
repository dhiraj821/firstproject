class ValueHolder {
int val = 25;
}
public class FinalRefTest {
public static void main(String[] args) {
final ValueHolder v = new ValueHolder();
v.val = 50;
System.out.print(v.val + " ");
// v = new ValueHolder(); // Line 9 (commented)
}
}