import java.util.Scanner;

public class lettercount {

    public static void main(String[] args) {

        Scanner nex = new Scanner(System.in);

        String a = nex.nextLine();
        char n = ' ';
        int count = 0;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != n) {
                count++;
            }
        }

        System.out.println("Number of letters is " + count);

        nex.close();
    }
}