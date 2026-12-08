
class Solution {

    static int n;

    public int minimumAverageDifference(int[] nums) {

        n = nums.length;

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            long rightAvg = (i == n - 1)
                ? 0
                : (totalSum - prefixSum) / (n - i - 1);

            long currAvg = Math.abs(leftAvg - rightAvg);

            if (currAvg < min) {
                min = currAvg;
                ans = i;
            }
        }

        return ans;
    }
}
