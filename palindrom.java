import java.util.Scanner;
public class palindrom {
    public static void main(String[] args) {
        Scanner nex = new Scanner(System.in);
        System.out.println("Enter the word / number : ");
        String n = nex.nextLine();
        String dig = n.toLowerCase();
        String rev ="";

        for(int i=dig.length()-1;i>=0;i--){
            rev=rev+dig.charAt(i);
        }
        if(dig.equals(rev)){
            System.out.println(n +" is Palindrom");
        }
        else{
            System.out.println(n +" is not Palindrom");
        }
    }
    
}
