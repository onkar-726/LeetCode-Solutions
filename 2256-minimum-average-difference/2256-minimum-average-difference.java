class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int avg[] = new int[n];
        long sum = 0;
        long rsum = 0;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            rsum = totalSum - sum;
            long leftAvg = sum / (i + 1);
            long rightAvg;
            if (i == n - 1) {
                rightAvg = 0;
            } else {
                rightAvg = rsum / (n - i - 1);
            }

            avg[i] = (int) Math.abs(leftAvg - rightAvg);
        }
        int min = 0;
        for (int i = 1; i < n; i++) {
            if (avg[i] < avg[min]) {
                min = i;
            }
        }

        return min;

    }
}