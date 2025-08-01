package example.leetcode;

import java.util.Arrays;



/*
            Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

        Example 1:
        Input: nums = [1,2,3,4,5,6,7], k = 3
        Output: [5,6,7,1,2,3,4]
        Explanation:
        rotate 1 steps to the right: [7,1,2,3,4,5,6]
        rotate 2 steps to the right: [6,7,1,2,3,4,5]
        rotate 3 steps to the right: [5,6,7,1,2,3,4]
        Example 2:
        Input: nums = [-1,-100,3,99], k = 2
        Output: [3,99,-1,-100]
        Explanation:
        rotate 1 steps to the right: [99,-1,-100,3]
        rotate 2 steps to the right: [3,99,-1,-100]

        Constraints:
        1 <= nums.length <= 105
        -231 <= nums[i] <= 231 - 1
        0 <= k <= 105

        Follow up:
        Try to come up with as many solutions as you can. There are at least three different ways to solve this problem.
        Could you do it in-place with O(1) extra space?
*/

public class RotateArray {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        int[] result = rotateArray(nums, k);
        System.out.println(Arrays.toString(result));
    }

    static int[] rotateArray(int[] nums, int k) {
        int[] result = Arrays.copyOf(nums, nums.length);
        int lastIndex = nums.length - 1;
        System.out.println("last index:" + lastIndex);
        for(int j = 0; j < k; j++) {
            int tempLast = nums[lastIndex];
            System.out.println("tempLast:" + tempLast);
            for (int i = lastIndex - 1; i >= 0; i--) {
                int toMove = result[i];
                System.out.println("toMove:" + toMove);
                result[i + 1] = toMove;
                System.out.println("inter result:" + Arrays.toString(result));
            }
            result[0] = tempLast;
            System.out.println("result:" + Arrays.toString(result));
        }

        return result;
    }


}