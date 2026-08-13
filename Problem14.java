//PROBLEM LINK: https://www.geeksforgeeks.org/problems/key-pair5616/1
/*
Given an array arr[]. Rotate the array to the left (counter-clockwise direction) by d steps, where d is a positive integer. 
Do the mentioned change in the array in place.

Note: Consider the array as circular.
*/

import java.util.Arrays;

public class Problem14 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 2, 3, 4, 5};
        int d1 = 2;

        int[] arr2 = new int[]{2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        int d2 =3;
        
        rotateArr(arr1, d1);
        rotateArr(arr2, d2);
    }

     public static void rotateArr(int arr[], int d) {
        int n =arr.length;
        if(d>n){
            d=d%n;
        }
        reverse(arr, 0, d-1);
        reverse(arr, d, n-1);
        reverse(arr, 0, n-1);
        System.out.println(Arrays.toString(arr));

    }

    public static void reverse(int[] arr,int start, int end){
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
