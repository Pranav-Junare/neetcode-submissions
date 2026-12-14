class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        dfs(nums, new ArrayList<>(), new boolean[nums.length]);
        return res;
    }
    void dfs(int nums[], List<Integer> permutation, boolean[] ba){
        if(permutation.size()==nums.length){
            res.add(new ArrayList<>(permutation));
            return;
        }
        
        for(int i=0;i<nums.length;i++){
            if(!ba[i]){
                ba[i]=true;
                permutation.add(nums[i]);
                dfs(nums, permutation, ba);
                permutation.remove(permutation.size()-1);
                ba[i]=false;
            }

        }
    }
}