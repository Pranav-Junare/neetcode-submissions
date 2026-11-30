class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        /*
        Now lets use sliding window cuz all elements are positive
        Tho kya i can use?
        Using conditions?
        Lets start with an unoptimized route
        O(n)^2 complexity, nested loops and a min variable to keep track
        */

        // int min = Integer.MAX_VALUE;
        // for(int i=0;i<nums.length;i++){
        //     int sum=0;
        //     for(int j=i;j<nums.length;j++){
        //         sum+=nums[j];
        //         if(sum>=target){
        //             min=Math.min(j-i+1, min);
        //         }
        //     }
        // }
        // return min==Integer.MAX_VALUE?0:min;

        int min = Integer.MAX_VALUE;
        int l=0;
        int sum=0;
        for(int r=0;r<nums.length;r++){
            sum+=nums[r];
            while(sum>=target){
                min=Math.min(min, r-l+1);
                sum-=nums[l];
                l++;
            }
        }
        return min==Integer.MAX_VALUE?0:min;
    }
}