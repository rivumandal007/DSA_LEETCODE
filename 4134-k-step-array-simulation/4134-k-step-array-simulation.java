class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while(k > 0){
            int update [] = nums.clone();
            for(int i = 0; i < nums.length; i++){
                
                if(i > 0){
                    if(nums[i] > nums[i - 1]){
                        update[i]++;
                    }                    
                }
                if(i < nums.length - 1){
                    if(nums[i] <= nums[i + 1]){
                        update[i]--;
                    }
                }
            }
            nums = update;
            k--;
        }
        return nums;
        
    }
}