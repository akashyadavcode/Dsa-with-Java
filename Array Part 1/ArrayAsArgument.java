public class ArrayAsArgument {
    
    public static void update(int marks[]){
        for(int i = 0; i<marks.length; i++){
            System.out.println(marks[i]);
            marks[i] = marks[i]+1;
        }
    }
    
    
    
    public static void main(String[] args){
        int marks[] = {97,98,99};
        update(marks);

        System.out.println("If we pass array as argument then the original array also change");

        for(int i = 0; i<marks.length; i++){
            System.out.println(marks[i]);
        }
    }
}
