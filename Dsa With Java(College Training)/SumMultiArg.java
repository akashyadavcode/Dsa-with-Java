//Q.1 Take numeric multiple arguments from user & print and display sum

public class SumMultiArg {
    public static void main(String[] args){
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int sum = a + b;
        System.out.println(sum);
    }
}

