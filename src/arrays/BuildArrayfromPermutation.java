package arrays;

import java.util.Arrays;

public class BuildArrayfromPermutation {

	public int[] buildArray(int[] nums) {

		int[] ans = new int[nums.length];

		for (int i = 0; i < nums.length; i++) {
			ans[i] = nums[nums[i]];
		}

		return ans;
	}

	public static void main(String[] args) {
		BuildArrayfromPermutation solution = new BuildArrayfromPermutation();

		int[] nums = {0, 2, 1, 5, 3, 4};

		System.out.println(Arrays.toString(solution.buildArray(nums)));
	}
}