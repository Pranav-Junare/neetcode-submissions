class Solution {
    int memo[];
    public int climbStairs(int n) {
        memo = new int[n+1];
        Arrays.fill(memo, -1);
        int res = dfs(0, n);
        return res;
    }
    int dfs(int i, int n){
        if(i>n)return 0;
        if(i==n)return 1;

        if(memo[i]!=-1) return memo[i];

        memo[i] = dfs(i+1,n)+dfs(i+2,n);
        return memo[i];
    }
}