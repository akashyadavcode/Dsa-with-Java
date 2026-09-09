public class SecondLargest {
    public static void main(String[] args){
        int arr[] = {1,1,1};

        int fLargest = arr[0];
        int sLargest = arr[0];

        for(int i = 0; i<arr.length; i++){
            if(arr[i]>fLargest){
                sLargest = fLargest;
                fLargest = arr[i];
            }
        }
        System.out.println("First Largest : "+fLargest);
        System.out.println("Second Largest : "+sLargest);
    }
}
