import java.util.Scanner;

class twoarr {
    public static void main(String[] args) {

        Scanner x = new Scanner(System.in);

        System.out.print("Enter array size of A: ");
        int z = x.nextInt();

        int a[] = new int[z];

        System.out.print("Enter array size of B: ");
        int y = x.nextInt();

        int b[] = new int[y];

        int count = 0;

        for (int k = 0; k < z; k++) {
            a[k] = x.nextInt();
        }

        System.out.println("Enter 2nd array values: ");

        for (int m = 0; m < y; m++) {
            b[m] = x.nextInt();
        }

        if (z == y) {

            for (int i = 0; i < z; i++) {
                if (a[i] == b[i]) {
                    count++;
                }
            }

            if (count == z) {
                System.out.println("Same array");
            } else {
                System.out.println("Not Same");
            }

        } else {
            System.out.println("Not Same");
        }

        x.close();
    }
}