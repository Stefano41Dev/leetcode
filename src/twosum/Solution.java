package twosum;

import java.util.Arrays;

public class Solution {

    static void main(String[] args) {
        int[] nums = {4,5,2,3};
        int target = 5;

        System.out.println(Arrays.toString(twoSum(nums, target)));
    }


    public static int[] twoSum(int[]nums, int target){
        int[] indexSum = new int[2];
        for(int i = 0; i < nums.length; i++){
           for(int e = i+1;e<nums.length;e++){
               if(nums[i] + nums[e] == target){
                   //Si
                   indexSum[0] = i;
                   indexSum[1] = e;
               }
           }
        }
        return indexSum;
    }
}
