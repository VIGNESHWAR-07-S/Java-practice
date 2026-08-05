import java.util.Scanner;

public class arrlargeval {
    public static void main(String[] args) {
        Scanner nex = new Scanner(System.in);
        
        System.out.print("Enter No of index in arr : ");
        int f = nex.nextInt();

        int a[] = new int[f];
        for (int j = 0; j < f; j++) {
            System.out.print("Enter values : ");
            a[j] = nex.nextInt();
        }

        int c = a[0];
        for (int i = 0; i < f; i++) {
            if (c < a[i]) {
                c = a[i];
            }
        }

        System.out.println("Largest value in array is : " + c);
        
        nex.close();
    }
}
