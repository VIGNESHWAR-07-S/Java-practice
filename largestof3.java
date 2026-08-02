import java.util.Scanner;

public class largestof3 {
    public static void main(String[] args) {
        Scanner nex = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = nex.nextInt();
        int b = nex.nextInt();
        int c = nex.nextInt();

        if (a >= b && a >= c) {
            System.out.println(a + " is the largest number.");
        } else if (b >= a && b >= c) {
            System.out.println(b + " is the largest number.");
        } else {
            System.out.println(c + " is the largest number.");
        }
    }
}
    
