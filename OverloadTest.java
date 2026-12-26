public class OverloadTest {
public static void test(Object o) {
System.out.print("Object ");
}
public static void test(String s) {
System.out.print("String ");
}
public static void main(String[] args) {
test(null);
}
}