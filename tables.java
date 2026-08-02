import java.util.Scanner;

public class tables {
    public static void main(String[] args) {
        Scanner ee = new Scanner(System.in);
        System.out.print("Enter table number: ");
        int num = ee.nextInt();
        System.out.print("Enter table Bottom: ");
        int b = ee.nextInt();

        for (int i = 1; i <= b; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
    
