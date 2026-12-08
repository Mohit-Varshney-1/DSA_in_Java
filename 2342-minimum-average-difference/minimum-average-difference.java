
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            leftSum += nums[i];

            // Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Calculate right average
            long rightAvg = 0;
            int rightCount = nums.length - i - 1;

            if (rightCount != 0) {
                rightAvg = (totalSum - leftSum) / rightCount;
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
