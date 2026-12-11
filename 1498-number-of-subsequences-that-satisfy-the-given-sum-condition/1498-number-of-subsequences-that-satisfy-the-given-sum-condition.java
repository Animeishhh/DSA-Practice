
import java.util.Arrays;

class Solution {
    public int numSubseq(int[] nums, int target) {

        int mod = 1000000007;

        Arrays.sort(nums);

        int left = 0;
        int right = nums.length - 1;

        // Precalculate powers of 2
        int[] pow = new int[nums.length];

        pow[0] = 1;

        for (int i = 1; i < nums.length; i++) {
            pow[i] = (pow[i - 1] * 2) % mod;
        }

        int ans = 0;

        while (left <= right) {

            if (nums[left] + nums[right] <= target) {

                ans = (ans + pow[right - left]) % mod;

                left++;

            } else {

                right--;
            }
        }

        return ans;
    }
}
