
class Solution {
    public int alternatingSubarray(int[] nums) {
        int n = nums.length;
        int ans = -1;

        for (int i = 0; i < n - 1; i++) {

            if (nums[i + 1] - nums[i] == 1) {
                int count = 2;

                for (int j = i + 1; j < n - 1; j++) {

                    if ((count % 2 == 0 && nums[j + 1] - nums[j] == -1) ||
                        (count % 2 == 1 && nums[j + 1] - nums[j] == 1)) {
                        count++;
                    } else {
                        break;
                    }
                }

                ans = Math.max(ans, count);
            }
        }

        return ans;
    }
}
