import java.util.Scanner;

class InvalidGradeException extends Exception {
    InvalidGradeException(String message) {
        super(message);
    }
}

public class oopslab12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade: ");
        String grade = sc.next().toUpperCase();

        try {
            if (!grade.matches("A|B|C|D|F")) {
                throw new InvalidGradeException(
                    "Invalid grade! Valid grades are A, B, C, D, and F."
                );
            }

            System.out.println("Valid Grade: " + grade);
        }
        catch (InvalidGradeException e) {
            System.out.println("InvalidGradeException: " +
                               e.getMessage());
        }
    
        sc.close();
    }
}