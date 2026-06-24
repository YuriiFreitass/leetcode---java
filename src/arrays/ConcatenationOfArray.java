package arrays;

import java.util.Arrays;

public class ConcatenationOfArray {

	public int[] getConcatenation(int[] nums) {

		int[] ans = new int[nums.length * 2];

		for (int i = 0; i < nums.length; i++) {

			ans[i] = nums[i];

			ans[i + nums.length] = nums[i];
		}

		return ans;
	}

	public static void main(String[] args) {

		ConcatenationOfArray solution = new ConcatenationOfArray();

		int[] nums = {1, 2, 1};

		System.out.println(Arrays.toString(solution.getConcatenation(nums)));
	}
}