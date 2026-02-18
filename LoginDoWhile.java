import java.util.Scanner;

public class LoginDoWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int correctStudent = 218405;
        String correctPassword = "pass123";

        int student;
        String password;

        do {
            System.out.print("Enter student number: ");
            student = input.nextInt();

            System.out.print("Enter password: ");
            password = input.next();

        } while (student != correctStudent || !password.equals(correctPassword));

        System.out.println("Access Granted");
    }
}
