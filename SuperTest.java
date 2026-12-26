class X {
int num = 100;
}
class Y extends X {
int num = 200;
void print() {
System.out.print(super.num + " " + this.num);
}
}
public class SuperTest {
public static void main(String[] args) {
new Y().print();
}
}