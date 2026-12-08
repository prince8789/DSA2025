class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] suffix = new long[n];
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }
        int a = 0;
        long min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = suffix[i + 1] / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < min) {
                min = diff;
                a = i;
            }
        }
        return a;
    }
}