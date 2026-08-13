//PROBLEM LINK :https://www.geeksforgeeks.org/problems/kth-smallest-element5635/1
/*
Given an integer array arr[] and an integer k, find and return the kth smallest element in the given array.
Note: The kth smallest element is determined based on the sorted order of the array.
Time Complexity : 0(n logk)
Space Complexity : 0(k)
*/

import java.util.Arrays;
public class Problem13 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{10, 5, 4, 3, 48, 6, 2, 33, 53, 10};
        int k1 =4;

        int[] arr2 = new int[]{7, 10, 4, 3, 20, 15};
        int k2 =3;
        System.out.println(kthSmallest(arr1, k1));
        System.out.println(kthSmallest(arr2, k2));
    }

    public static int kthSmallest(int[] arr, int k){
        Arrays.sort(arr);
        return arr[k-1];
    }
}
