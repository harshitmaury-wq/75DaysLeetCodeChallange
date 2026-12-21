class Solution {
    public int countGoodArrays(int[] nums) {
        int[][] dp = new int[nums.length][101] ;
        for(int[] ele : dp ) Arrays.fill(ele, -1) ;
        

        return fun(nums, 0, 0, dp) ;
    }
    int fun(int[] nums, int s, int prev, int[][] dp) {
        if(s == nums.length) return 1;

        if(dp[s][prev] != -1) return dp[s][prev] ;
        int c = 0 ;

        if(s == 0) {
            for(int i =1 ; i<=nums[s]; i++) {
            c += fun(nums, s+1, i, dp) ;
             c%=1000000007 ;
            }
        }
        else {
        for(int i = prev-1 == 0 ? 1 : prev-1 ; i<=nums[s] && i<=prev+1 ; i++) {
            
             c+=fun(nums, s+1, i, dp);
             c%=1000000007 ;

           
        }
        }
        return dp[s][prev]= c ;
    }
}