public class VarargsOverload {
static void test(int a, int b) {
System.out.print("Exact ");
}
public static void main(String[] args) {
test(4, 8);
test(4);
}
static void test(int... nums) {
System.out.print("Varargs ");
}
}