class Animal {}
class Dog extends Animal {
void bark() { System.out.print("Woof "); }
}
public class CastTest {
public static void main(String[] args) {
Animal a = new Animal();
Dog d = (Dog) a;
d.bark();
}
}