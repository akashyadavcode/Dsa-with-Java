import java.util.Scanner;
class RockPaperSci{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        
        String r = "rock";
        String p = "paper";
        String s = "Scissors";

        System.out.print("Enter Your Move : ");
        String m =  sc.next();

        if(m == r){
            System.out.print(s);
        }else if(m == p){
            System.out.print(r);
        }else{
            System.out.print(p);
        }


    }
}