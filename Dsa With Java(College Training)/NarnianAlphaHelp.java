import java.util.Scanner;

public class NarnianAlphaHelp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Character : ");
        char inp = sc.next().charAt(0);

        char c = Character.toLowerCase(inp);
        if (Character.isLetter(c)) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                System.out.print("Vowel");
            } else {
                System.out.print("Consonant");
            }
        }else{
            System.out.println("Not Alphabet");
        }

    }
}
