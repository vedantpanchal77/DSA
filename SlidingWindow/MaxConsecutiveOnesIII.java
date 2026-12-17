/*
 * LeetCode 1004 - Max Consecutive Ones III
 *
 * Difficulty: Medium
 * Topics: Array, Sliding Window (Variable Size)
 *
 * Given a binary array nums and an integer k, return the maximum
 * number of consecutive 1s if you can flip at most k zeros.
 *
 * Example:
 * nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
 * Output: 6
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeros = 0;
        int max = 0;

        for (int right = 0; right < nums.length; right++) {
            // Include the current element in the window.
            if (nums[right] == 0) {
                zeros++;
            }

            // Shrink the window until it contains at most k zeros.
            while (zeros > k) {
                if (nums[left] == 0) {
                    zeros--;
                }
                left++;
            }

            // Update the maximum length of a valid window.
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
