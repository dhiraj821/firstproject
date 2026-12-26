class InitOrder {
static { System.out.print("S1 "); }
{ System.out.print("I1 "); }
InitOrder() { System.out.print("C1 "); }
public static void main(String[] args) {
System.out.print("M ");
new InitOrder();
new InitOrder();
}
}