class Solution {
    int n;
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<> ();
        List<Integer> li = new ArrayList <> ();
        n = nums.length;
        backtrack(nums, ans, li);
        return ans;
        
    }

    private void backtrack(int [] nums, List<List<Integer>> ans, List<Integer> li){
        
        if(li.size() == n){
            List<Integer> copy = new ArrayList<>(li);
            ans.add(copy);

            return;
        }
        
        for(int i = 0; i < n; i++){
            if(nums[i] != 11){
                li.add(nums[i]);
                int temp = nums[i];
                nums[i] = 11;
                backtrack(nums, ans, li);
                nums[i] = temp;
                li.remove(li.size() - 1);
            }

        }


    }

}