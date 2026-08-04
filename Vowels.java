import java.util.Scanner;
public class vowels {
    public static void main(String[] args) {
        Scanner nex = new Scanner(System.in);
        String ne = nex.nextLine();
        String v = ne.toLowerCase();
        int count =0 ,con =0, c=0;
        char m;
        for(int i=0;i<v.length();i++){
            m = v.charAt(i);

            if(m=='a' ||m=='e' ||m=='i'||m=='o' ||m=='u'){
                count++;
            }
            else if(Character.isLetter(m)){
                con++;
            }
            else{
                c++;
            }
        }
        System.out.println("This word contains "+count+" Number of Vowels");
        System.out.println("This word contains "+con+" Number of Consonents");
        

    }
}
