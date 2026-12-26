class Root {
static { System.out.print("1 "); }
Root() { System.out.print("2 "); }
}
class Leaf extends Root {
static { System.out.print("3 "); }
Leaf() { System.out.print("4 "); }
}
public class OrderTest {
public static void main(String[] args) {
new Leaf();
}
}