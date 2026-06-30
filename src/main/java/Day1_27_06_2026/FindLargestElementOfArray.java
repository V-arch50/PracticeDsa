package Day1_27_06_2026;

public class FindLargestElementOfArray {

    public static int findlargestindex(int[] arr){
        int largestIndex = 0;

        for(int i=0;i<arr.length;i++){

            if (arr[i]>=arr[largestIndex]){
                largestIndex = i;
            }
        }
        return largestIndex;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int result = findlargestindex(arr);
        System.out.println("Largest Index: " +result);
    }
}

