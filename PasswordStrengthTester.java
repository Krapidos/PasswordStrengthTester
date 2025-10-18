import java.util.Scanner;

public class PasswordStrengthTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your password to test: ");
        String password = sc.nextLine();

        int score = getStrengthScore(password);

        if (score < 3) {
            System.out.println("Strength: WEAK");
        } else if (score < 5) {
            System.out.println("Strength: MEDIUM");
        } else {
            System.out.println("Strength: STRONG");
        }
    }

    public static int getStrengthScore(String password) {
        int score = 0;

        if (password.length() >= 8) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) score++;

        return score;
    }
}
