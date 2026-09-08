import java.util.Scanner;

public class TempCheck {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Temperature : ");

         if(sc.hasNextInt()){
            int temp = sc.nextInt();
            if(temp>0 && temp<50){
                System.out.println("Safe for outdoor activities");
            }
            else if(temp>=50){
                System.out.print("Too Hot");
            }
            else{
                System.out.println("Too cold for outdoor activites");
            }
        }else{
            System.out.println("You Entered Non-Integer value");
        }
    }
}
