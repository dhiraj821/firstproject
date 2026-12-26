import java.util.Scanner;
class InvalidGradeException extends Exception {
    public InvalidGradeException() {
        super("Grade must be between a valid grade");
    }
    public InvalidGradeException(String message) {` 
        super(message);
    }
}
public class oopslab11 {
    public static void validateGrade(String grade) throws InvalidGradeException {
        boolean isValid = grade.equals("A+") || grade.equals("A") || 
                          grade.equals("B") || grade.equals("C") || 
                          grade.equals("D") || grade.equals("F");
        if (!isValid) {
            throw new InvalidGradeException("Grade must be between a valid grade");
        }
        System.out.println("Valid grade entered: " + grade);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student's grade (A+, A, B, C, D, F): ");
        String grade = scanner.nextLine().trim();
        try {
            validateGrade(grade);
        } catch (InvalidGradeException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}