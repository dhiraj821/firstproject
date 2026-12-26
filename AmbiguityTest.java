public class AmbiguityTest {
public static void test(String s) {
System.out.print("String ");
}
public static void test(Integer i) {
System.out.print("Integer ");
}
public static void main(String[] args) {
test(null);
}
} 