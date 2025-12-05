import java.util.Scanner;
public class Main {
    static boolean hasUpper(String pw) {
        for (int i = 0; i < pw.length(); i++) {
            if (Character.isUpperCase(pw.charAt(i))) return true;
        }
        return false;
    }
    static boolean hasNumber(String pw) {
        for (int i = 0; i < pw.length(); i++) {
            if (Character.isDigit(pw.charAt(i))) return true;
        }
        return false;
    }
    static boolean isLongg(String pw) {
        return pw.length() >= 8;
    }
    static String checkStrength(String pw) {
        int score = 0;
        if (hasUpper(pw)) score++;
        if (hasNumber(pw)) score++;
        if (isLongg(pw)) score++;
        if (score == 3) return "Strong";
        else if (score == 2) return "Mid";
        else return "weakkkk";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pw = sc.nextLine();
        System.out.println("Strength: " + checkStrength(pw));
        sc.close();
    }
}