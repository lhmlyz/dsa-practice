// https://leetcode.com/problems/running-sum-of-1d-array/

class SumOfArray {
    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int prevSum = result[i - 1];
            result[i] = nums[i] + prevSum;
            // prevSum[0] = 1;
            // nums[1] -> 2 + 1 = 3;
            // prevSum[1] = 3;
            // nums[2] -> 3 + 3 = 6;
            // prevSum[2] = 6;
            // nums[3] -> 4 + 6 = 10;

        }
        return result;
    }
}