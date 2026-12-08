class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int var = 0;
            while (nums[i] != 0) {
                nums[i] = nums[i] / 10;
                var++;
            }
            if (var % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}