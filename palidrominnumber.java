import java.util.Scanner;
public class palidrominnumber {
    public static void main(String[] args) {
        Scanner nex = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = nex.nextInt();

        int originalNum = num;
        int rev = 0;

        while (num > 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }

        if (originalNum == rev) {
            System.out.println(originalNum + " is a Palindrome");
        } else {
            System.out.println(originalNum + " is not a Palindrome");
        }
    }
}