import java.util.Scanner;
public class evenorodd {
    public static void main(String[] args) {
        Scanner cc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = cc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }
}
    

