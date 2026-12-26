public class TaskB {
    public static void main(String[] args) {
        String[] numbers = {"10", "5", "0", "abc", null};
        try {
            for (String str : numbers) {
                try {
                    int num = Integer.parseInt(str);
                    int result = 100 / num;
                    System.out.println("100 / " + num + " = " + result);
                }
                catch (ArithmeticException e) {
                    System.out.println(
                        "ArithmeticException: Cannot divide by zero."
                    );
                }
                catch (NumberFormatException e) {
                    System.out.println(
                        "NumberFormatException: Invalid number format."
                    );
                }
                catch (NullPointerException e) {
                    System.out.println(
                        "NullPointerException: Null value encountered."
                    );
                }
            }
        }
        finally {
            System.out.println("Processing completed for all entries");
        }
    }
}