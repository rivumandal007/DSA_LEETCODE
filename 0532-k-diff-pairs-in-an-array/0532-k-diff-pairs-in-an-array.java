class Solution {
    public int findPairs(int[] nums, int k) {
        if(k < 0){
            return 0;
        }

        HashSet <Integer> seen = new HashSet<>();
        HashSet <Integer> ans = new HashSet<>();

        for(int num : nums){
            
            if(seen.contains(num - k)){
                ans.add(num -k );
            }
            if(seen.contains(num + k)){
                ans.add(num);
            }
            seen.add(num);
        }
        return ans.size();
    }
}