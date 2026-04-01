import java.util.Scanner;

public class Task4
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = scanner.nextLine();

        System.out.print("Enter second string: ");
        String s2 = scanner.nextLine();


        String s1s2 = s1.concat(s2);
        String s2s1 = s2.concat(s1);

        System.out.println("First + Second: " + s1s2);
        System.out.println("Second + First: " + s2s1);


        if (s1s2.equals(s2s1)) {
            System.out.println("The concatenations ARE equal (alternating).");
        } else {
            System.out.println("The concatenations are NOT equal.");
        }
    }
}
