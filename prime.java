import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner nex = new Scanner(System.in);
        int n = nex.nextInt();
        int count = 0;
        if(n<1){
            System.out.println("Not a Prime number");
        }
        else{
            for(int i=2;i<n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count>0){
            System.out.println("Not a Prime Number");
        }
        else{
            System.out.println("Prime Number");
        }
        }
        nex.close();
    }
}