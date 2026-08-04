import java.util.Scanner;

public class reversearr {

    public static void main(String[] args) {

        Scanner ne = new Scanner(System.in);

        System.out.print("enter array size : ");
        int n = ne.nextInt();

        int a[] = new int[n];
        int j = 0;
        int b[] = new int[n];

        for (int q = 0; q < n; q++) {
            a[q] = ne.nextInt();
        }

        for (int i = n - 1; i >= 0; i--) {
            b[j] = a[i];
            j = j + 1;
        }

        for (int k = 0; k < n; k++) {
            System.out.print(b[k] + " ");
        }

        ne.close();
    }
}