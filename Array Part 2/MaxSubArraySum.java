public class MaxSubArraySum {
    public static void main(String[] args){
        int arr[] = {2,4,6,8,10};

        int maxArrSum = 0;
        for(int i = 0; i<arr.length; i++){
            for(int j = i; j<arr.length; j++){
                int currSum = 0;
                for(int k = i; k<=j; k++){
                    currSum += arr[k];
                }
                System.out.println(currSum);

                if(currSum>maxArrSum){
                    maxArrSum = currSum;
                }
            }
            System.out.println();
        }

        System.out.print("Maximum SubArray Sum = : "+maxArrSum);
    }
}
