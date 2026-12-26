abstract class AbstractWriter {
AbstractWriter() {
System.out.print("Writer-Init ");
}
abstract void write();
}
class PDFWriter extends AbstractWriter {
void write() {
System.out.print("Writing-PDF ");
}
}
public class AbstractTest {
public static void main(String[] args) {
AbstractWriter aw = new PDFWriter();
aw.write();
}
}