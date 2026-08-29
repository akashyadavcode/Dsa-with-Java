public class CreatingArray{
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println("\n Creating New Array");

        int arr2[] = new int[5];

        for(int i = 0; i<arr2.length; i++){
            arr2[i] = i;
        }
        for(int i = 0; i<arr2.length; i++){
            System.out.print(arr2[i]+" ");
        }

        System.out.println();
        int arr3[][] = {{1,2},{3,4},{5,6}};
        for(int i = 0; i<arr3.length; i++){
            for(int j = 0; j<arr3[0].length; j++){
                System.out.println(arr3[i][j]);
            }
        }
    }
}