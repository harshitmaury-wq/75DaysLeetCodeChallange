class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int max = nums[0] ;
        int min = nums[0] ;

        int currmax  = nums[0] ;
        int currmin = nums[0] ;

        for(int i = 1 ; i<nums.length; i++) {

            if(currmax + nums[i] < nums[i]) currmax = nums[i] ;
            else currmax += nums[i] ;

            if(currmin + nums[i] > nums[i]) currmin = nums[i] ;
            else currmin += nums[i] ;

            max = Math.max(max, currmax) ;
            min = Math.min(min, currmin) ;

        }

        return Math.max(Math.abs(min), Math.abs(max)) ;
    }
}