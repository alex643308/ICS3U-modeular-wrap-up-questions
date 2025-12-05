import java.util.Scanner;
public class Main {
    static int countVowels(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = Character.toLowerCase(word.charAt(i));
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') count++;
        }
        return count;
    }
    static int countConsonants(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = Character.toLowerCase(word.charAt(i));
            if (Character.isLetter(c) && !(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')) count++;
        }
        return count;
    }
    static String reverse(String word) {
        String rev = "";
        for (int i = word.length()-1; i >= 0; i--) {
            rev += word.charAt(i);
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        System.out.println("how manu Vowels: " + countVowels(word));
        System.out.println("how many Consonants: " + countConsonants(word));
        System.out.println("hwo manby Reversed: " + reverse(word));
        scanner.close();
    }
}