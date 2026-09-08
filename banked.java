import java.util.Scanner;

class bank{
    int balance = 5000;

    void set(int balance ){
        this.balance = this.balance + balance;
    }

    void get(int bal){
        this.balance = this.balance - bal;
    }
}
class banked {
    public static void main(String[] args){
        Scanner v = new Scanner(System.in);
        bank b1 = new bank();
        boolean ben = true;
        while(ben){
        System.out.println("Withdraw press 1");
        System.out.println("Deposit press 2");
        System.out.println("Check balance press 3");
        System.out.println("To Exit press 4");
        int n = v.nextInt();

        if(n==1){
            System.out.print("Enter withdraw amount : ");
            int z = v.nextInt();
            if(b1.balance>=z){
                b1.get(z);
            }
            System.out.print("Balance : ");
            System.out.println(b1.balance);
        }
        else if(n==2){
            System.out.print("Enter Deposit amount : ");
            int j = v.nextInt();
            b1.set(j);
            System.out.print("Balance : ");
            System.out.println(b1.balance);
        }
        else if(n==3){
            System.out.print("Balance : ");
            System.out.println(b1.balance);
        }
        else if(n==4){
            System.out.print("Closed");
        }
        else if(n==5){
            ben = false ;
        }
        else{
            System.out.print("Enter valid number :");

        }

    }
    }
}

