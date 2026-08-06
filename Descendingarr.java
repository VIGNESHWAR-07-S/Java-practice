import java.util.Scanner;

public class ass {

    public static void main(String[] args) {

        Scanner nex = new Scanner(System.in);

        System.out.println("Enter no of arr index : ");
        int b = nex.nextInt();

        int a[] = new int[b];

        for (int i = 0; i < b; i++) {
            System.out.print("Enter value : ");
            a[i] = nex.nextInt();
        }

        for (int j = 0; j < b; j++) {
            for (int k = j + 1; k < b; k++) {
                if (a[j] < a[k]) {
                    int t = a[j];
                    a[j] = a[k];
                    a[k] = t;
                }
            }
        }

        System.out.println("Descending Order:");

        for (int i = 0; i < b; i++) {
            System.out.println(a[i]);
        }

        nex.close();
    }
}