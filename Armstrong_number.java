import java.util.*;
public class Armstrong_number {
    public static void main(String[] args){
    Scanner r = new Scanner(System.in);
    int n = r.nextInt();
    int v = n,t=n;
    int ves =0 , beg =0,count=0,sec =0;
    
    while(n!=0){
        ves = n%10;
        count=count+1;
        n=n/10;
    }
    for(int i=1;i<=count;i++){
        ves=v%10;
        beg= (int)Math.pow(ves, count)+beg;
        v=v/10;
    }

    
    if(t==beg){
        System.out.println(" Armstrong number");
    }
    else{
        System.out.println("Not a  Armstrong number");
    }


}
}