//Problem Link: https://www.geeksforgeeks.org/problems/majority-element-1587115620/1
/*
Given an array arr[]. Find the majority element in the array. If no majority element exists, 
return -1.

Note: A majority element in an array is an element that appears strictly more than 
arr.size()/2 times in the array.
*/

public class Problem15 {
    // Input: arr[] = [1, 1, 2, 1, 3, 5, 1]
    // Output: 1
    // Explanation: Since, 1 is present more than 7/2 times, so it is the majority
    // element.

    public static int majorityElement(int[] arr) {
    
/* HashMap<Integer, Integer> map = new HashMap<>();
    for (int i : arr) {
        if (map.containsKey(i)) {
            map.put(i, map.get(i) + 1);
                if (map.get(i) > n / 2) {
                    return i;
                }
        } else {
            map.put(i, 1);
        }
} */
        int n = arr.length;
        if (arr.length == 1) {
            return arr[0];
        }
        int count = 0,candidate = 0;
        for (int i : arr) {
            if (count == 0) {
                candidate = i;
                count = 1;
            } else if (candidate == i) {
                count++;
            } else {
                count--;
            }
        }
        int count1 = 0;
        for (int i : arr) {
            if (candidate == i) {
                count1++;
                if (count1 > n / 2) {
                    return candidate;
                }
            }
        }     
        return -1;
    }

    public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 1, 2, 1, 3, 5, 1 };
        int[] arr2 = new int[] { 7 };
        int[] arr3 = new int[] { 2, 13 };
        System.out.println(majorityElement(arr1));
        System.out.println(majorityElement(arr2));
        System.out.println(majorityElement(arr3));
    }
}