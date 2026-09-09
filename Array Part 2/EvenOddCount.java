public class EvenOddCount {
    public static void main(String[] args){
        int evenCount = 0;
        int oddCount = 0;
        int arr[] = {1,2,3,4,5,6,7,8,9};

        for(int i = 0; i<arr.length; i++){
            if(arr[i]%2==0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }
        
        System.out.println("Even Numbers : "+evenCount);
        System.out.println("Odd Number : "+oddCount);
    }
}
