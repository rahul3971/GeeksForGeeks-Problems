//Problem Link: https://www.geeksforgeeks.org/problems/check-if-an-array-is-sorted0701/1
/*
Given an array arr[], check whether it is sorted in non-decreasing order. 
Return true if it is sorted otherwise false.
*/
public class Problem17 {
    public static boolean isSorted(int[] arr) {
        // code here
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        // Input: arr[] = [10, 20, 30, 40, 50]
        // Output: true
        // Explanation: The given array is sorted.
        int[] arr1 = new int[]{10,20,30,40,50};
        System.out.println(isSorted(arr1));

        int[] arr2 = new int[]{90, 80, 100, 70, 40, 30};
        System.out.println(isSorted(arr2));
    }
}
