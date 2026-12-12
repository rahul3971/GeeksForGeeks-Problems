//Problem Link: https://www.geeksforgeeks.org/problems/container-with-most-water0535/1
/*
Given an array arr[] of non-negative integers, where each element arr[i] represents the height of the 
vertical lines, find the maximum amount of water that can be contained between any two lines, 
together with the x-axis.
*/
public class Problem18 {
    public static int maxWater(int arr[]) {
        int left =0;
        int right = arr.length - 1;
        int maxWater = 0;
        while(left < right){
            int width = right - left;
            int h=Math.min(arr[left] , arr[right]);
            int curr_area = width * h;
            maxWater = Math.max(maxWater, curr_area);
            if(arr[left] < arr[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxWater; 
    }



    public static void main(String[] args) {
        int[] arr = new int[]{1, 5, 4, 3};
        System.out.println(maxWater(arr));
    }
}
