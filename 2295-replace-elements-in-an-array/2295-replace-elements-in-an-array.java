class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        for (int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == oldValue) {
                    nums[j] = newValue;
                    break;
                }
            }
        }

        return nums;
    }
}