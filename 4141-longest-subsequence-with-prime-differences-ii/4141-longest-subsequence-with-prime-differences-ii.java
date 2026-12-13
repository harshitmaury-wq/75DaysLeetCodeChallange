class Solution {
    static boolean[] sieve = new boolean[10000001] ;
     static {
        Arrays.fill(sieve, true);
        sieve[0] = false;
        sieve[1] = false;

        for (int i = 2; i * i < 10000001; i++) {
            if (sieve[i]) {
                for (int mul = i * i; mul < 10000001; mul += i) {
                    sieve[mul] = false;
                }
            }
        }
    }
    public int longestGoodSubsequence(int[] nums) {
        int[][] dp = new int[nums.length+2][nums.length+2] ;
        for(int[] ele : dp) Arrays.fill(ele, -1) ;

       
        return fun(nums, -1, 0, dp) ;
    }
    int fun(int[] nums, int p, int s, int[][] dp) {
        if(s==nums.length) return 0;

        if(dp[p+1][s] != -1) return dp[p+1][s] ;
        int diff = 0;

        if(p!=-1) 
        diff = Math.abs(nums[s]-nums[p]) ;

        if(p == -1 || sieve[diff]) {
            int take = 1 + fun(nums, s, s+1, dp) ;
            int skip = fun(nums, p, s+1, dp) ;

            return dp[p+1][s] = Math.max(take, skip) ;
        }
        else 
        return dp[p+1][s] = fun(nums, p, s+1, dp) ;

    }
 
}