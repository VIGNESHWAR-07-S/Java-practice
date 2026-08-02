import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner VV = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = VV.nextInt();

        int rev = 0;
        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }

        System.out.println("Reversed Number: " + rev);
    }
}
