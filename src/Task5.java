import java.util.Scanner;

public class Task5
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = scanner.nextLine().toLowerCase();


        String reversed = new StringBuilder(word).reverse().toString();

        if (word.equals(reversed)) {
            System.out.println("\"" + word + "\" IS a palindrome.");
        } else {
            System.out.println("\"" + word + "\" is NOT a palindrome.");
        }
    }
}
