class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap <Integer, Integer> map = new HashMap <> ();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i] , i);
        }

        for(int i = 0; i < operations.length; i++){
            int old_num = operations[i][0];
            int new_num = operations[i][1];

            int idx = map.get(old_num);

            nums[idx] = new_num;

            map.remove(old_num);
            map.put(new_num, idx);
        }
        return nums;
    }
}