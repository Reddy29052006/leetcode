class LongestNondecreasingSubarraySolution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int maxCount = 1, preCount = 0;
        int l = 0;

        while (l < n) {
            int r = l;

            while (r + 1 < n && nums[r] <= nums[r + 1])
                r++;

            int length = r - l + 1;

            maxCount = Math.max(maxCount, Math.min(n, length + 1));

            if (l > 0 && (preCount == 1 || length == 1 || nums[l - 2] <= nums[l] || nums[l - 1] <= nums[l + 1])) {
                maxCount = Math.max(maxCount, preCount + length);
            }

            preCount = length;
            l = r + 1;
        }

        return maxCount;
    }
}

public class longestSubarray3738 {
    public static void main(String[] args) {
        int nums[] = { 1, 5, -10, 5 };

        LongestNondecreasingSubarraySolution sol = new LongestNondecreasingSubarraySolution();
        int length = sol.longestSubarray(nums.clone());

        System.out.println("length = " + length);
    }
}