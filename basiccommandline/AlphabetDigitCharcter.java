import java.util.*;

public class AlphabetDigitCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your value");
        char ch = sc.next().charAt(0);  // read character
        int v = (int) ch;               // get ASCII value

        if ((v >= 65 && v <= 90) || (v >= 97 && v <= 122)) {
            System.out.println("Given data is Alphabet");
        } 
        else if (v >= 48 && v <= 57) {
            System.out.println("Given data is Digit");
        } 
        else {
            System.out.println("Given data is Special Symbol");
        }
    }
}
