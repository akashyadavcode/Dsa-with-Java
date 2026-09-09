public class PalindromeArr {

    public static boolean palindrome(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            if (arr[start] != arr[end]) {
                return false;
            } 
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        int arr[] = { 1,2,3,2,1 };
        boolean isPalindrome = palindrome(arr);

        if(isPalindrome){
            System.out.println("Palindrome Number");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
