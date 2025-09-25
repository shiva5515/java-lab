import java.util.Scanner;

public class CharacterClassifier {
    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        
     
        System.out.print("Enter a single character: ");
        String input = scanner.nextLine();
        
        
        if (input.length() != 1) {
            System.out.println("Please enter exactly one character.");
            scanner.close();
            return;
        }
        
        
        char ch = input.charAt(0);
        
        
        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch + " is a vowel.");
                break;
                
            case 'b':
            case 'c':
            case 'd':
            case 'f':
            case 'g':
            case 'h':
            case 'j':
            case 'k':
            case 'l':
            case 'm':
            case 'n':
            case 'p':
            case 'q':
            case 'r':
            case 's':
            case 't':
            case 'v':
            case 'w':
            case 'x':
            case 'y':
            case 'z':
                System.out.println(ch + " is a consonant.");
                break;
                
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                System.out.println(ch + " is a number.");
                break;
                
            default:
                System.out.println(ch + " is neither a vowel, consonant, nor a number.");
                break;
        }
        
     
        scanner.close();
    }
}