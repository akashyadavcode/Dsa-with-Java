// Find missing number in 1 to n range

public class MissingNumArr {

    public static int findMissingNum(int arr[]){
        // Find largest number form array
        int largestNum = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>largestNum){
                largestNum = arr[i];
            }
        }
       
        // Sum of all numbers in given Array
        int n = largestNum;
        int arrSum = 0;
        for(int i = 0; i<arr.length; i++){
            arrSum = arrSum + arr[i];
        }

        // Math sum - n(n+1)/2
        int actualSum = n*(n+1)/2;

        // Missing value

        int missValue = actualSum - arrSum;
        return missValue;
    }

    public static void main(String[] args) {
        int arr[] = { 1,2,4};
        System.out.println(findMissingNum(arr));
    }
}
