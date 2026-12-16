import java.util.HashMap;

// Longest Subarray with At Most K Distinct Integers
// Approach: Variable Size Sliding Window + HashMap
// Time Complexity: O(n)
// Space Complexity: O(k) in the usual case

class Solution {
    public int longestSubarray(int[] nums, int k) {
        int left = 0;
        int maxLength = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            // Add the current number and update its frequency
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            // Shrink the window while it contains more than k distinct numbers
            while (map.size() > k) {
                int leftNumber = nums[left];

                map.put(leftNumber, map.get(leftNumber) - 1);

                // Remove the number when its frequency becomes zero
                if (map.get(leftNumber) == 0) {
                    map.remove(leftNumber);
                }

                left++;
            }

            // Update the maximum valid window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
