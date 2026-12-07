import java.util.Arrays;

class TwoSum {
	public static void main(String[] args) {
		int[] arr = {2, 7, 11, 15};
		var result = twoSum(arr, 9);
		System.out.println(Arrays.toString(result));
	}


	public static int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
		for (int i = 0; i < nums.length; i++) {
			for (int j = 1; j < nums.length - 1; j++) {
				if ((nums[i] + nums[j]) == target) {
					result[0] = i;
					result[1] = j;
					return result;
				}
			}
		}
		return result;
	}
}