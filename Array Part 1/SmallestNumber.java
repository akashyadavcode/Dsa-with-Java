public class SmallestNumber {
    
    public static int sNumber(int[] arr){
        int smallest = arr[0];

        for(int i = 1; i<arr.length; i++){
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        return smallest;
    }

    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int smallest = sNumber(arr);
        System.out.println(smallest);
    }
}
