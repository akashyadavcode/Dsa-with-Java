public class LargestNumberArray {

    public static int lNumber(int arr[]){
        int largest = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String [] args){
        int arr[] = {1,2,3,4,5,6,17,8,9,10};
       int largest =  lNumber(arr);
       System.out.println(largest);
    }
}
