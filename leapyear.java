import java.util.Scanner;

class leapyear{
    public static void main(String[] args) {
        Scanner vc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = vc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
    }
}
