/* Problem: Remove Duplicates Sorted Array
Problem Link: https://www.geeksforgeeks.org/problems/remove-duplicate-elements-from-sorted-array/1

You are given a sorted array arr[] containing positive integers. Your task is to remove all duplicate elements 
from this array such that each element appears only once. Return an array containing these distinct elements in 
the same order as they appeared.
*/

import java.util.ArrayList;

public class Problem19 {
    public static ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
        res.add(arr[0]);

        for(int i =1;i < arr.length; i++){
            if(arr[i] != arr[i-1]){
                res.add(arr[i]);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 2, 2, 3, 3 };
        System.out.println(removeDuplicates(arr).toString());
    }
}
