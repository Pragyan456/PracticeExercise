package example.leetcode;

public class LuckyInteger {
    /*
        Given an array of integers arr, a lucky integer is an integer that has a frequency in the array
        equal to its value.Return the largest lucky integer in the array. If there is no lucky integer return -1.

        Example 1:
        Input: arr = [2,2,3,4]
        Output: 2
        Explanation: The only lucky number in the array is 2 because frequency[2] == 2.

        Example 2:
        Input: arr = [1,2,2,3,3,3]
        Output: 3
        Explanation: 1, 2 and 3 are all lucky numbers, return the largest of them.

        Example 3:
        Input: arr = [2,2,2,3,3]
        Output: -1
        Explanation: There are no lucky numbers in the array.

        Constraints:
        1 <= arr.length <= 500
        1 <= arr[i] <= 500
     */
    public int findLucky(int[] arr) {
        int[] freq = new int[501];
        for (int i : arr) {
            freq[i]++;
        }
        for (int i = 500; i > 0; i--) {
            if (freq[i] == i) {
                return i;
            }
        }
        return -1;
    }
        // Alternative solution using a HashMap
            //        Map<Integer, Integer> freq = new HashMap<>();
            //        for (int i : arr) {
                    // freq.put(i, freq.getOrDefault(i, 0) + 1);
            //        }
                //     int maxLucky = -1;
                //     for (int key : freq.keySet()) {
                //         if (freq.get(key) == key) {
                //             maxLucky = Math.max(maxLucky, key);
                //         }
                //     }
                //     return maxLucky;
                // }
    public static void main(String[] args) {
        LuckyInteger luckyInteger = new LuckyInteger();

        // Test cases
        int[][] testCases = {{2, 2, 3, 4}, {1, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3}};
        int[] expectedOutputs = {2, 3, -1};

        for (int i = 0; i < testCases.length; i++) {
            int[] input = testCases[i];
            int expected = expectedOutputs[i];

            int result = luckyInteger.findLucky(input);
            System.out.println(result == expected ? "PASSED" : "FAILED");
        }
    }

}
