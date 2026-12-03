class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int low = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        for (int high = 0; high < n; high++) {
            sum += nums[high];
            while (sum >= target) {
                int len = high - low + 1;
                minLen = Math.min(minLen, len);
                sum -= nums[low];
                low++;
            }
        }
        if (minLen == Integer.MAX_VALUE) {
            return 0;
        }
        return minLen;
    }
}
