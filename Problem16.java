//Problem Link: https://www.geeksforgeeks.org/problems/first-repeating-element4018/1
/*
Given an array arr[], find the first repeating element index. The element should occur 
more than once and the index of its first occurrence should be the smallest.

Note:- The position you return should be according to 1-based indexing.

Expected Complexities-
Time Complexity: O(n)
Auxiliary Space: O(n)
*/

import java.util.HashSet;

public class Problem16 {

    public static int firstRepeated(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        int result= -1;
        for(int i =arr.length-1;i>=0;i--){
            if(set.contains(arr[i])){
                result = i+1;
            }else{
                set.add(arr[i]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
    // Input: arr[] = [1, 5, 3, 4, 3, 5, 6]
    // Output: 2
    // Explanation: 5 appears twice and its first appearance is at index 2 which is less than 3 whose first the occurring index is 3.
        int[] arr1 = new int[]{1, 5, 3, 4, 3, 5, 6};
        int[] arr2 = new int[]{1,2,3,4};
        System.out.println(firstRepeated(arr1));
        System.out.println(firstRepeated(arr2));
    }
}
