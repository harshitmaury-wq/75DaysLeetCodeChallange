class Solution {
    public long maxProduct(int[] nums) {
        
        int n = nums.length ;
        int start = n - 3 ;
        Arrays.sort(nums) ;

        long max = Long.MIN_VALUE ;
        for(int i = 1; i<=3; i++) {
            int newstart = (start + i) % n ;
            int two = (newstart+1)%n ;
            int three = (newstart+2)%n ;

            max = Math.max(max, (long)(1L*100000*nums[two]*nums[three])) ;
            max = Math.max(max, (long)(1L*(-100000)*nums[two]*nums[three])) ;
            max = Math.max(max, (long)(1L*nums[newstart]*100000*nums[three])) ;
            max = Math.max(max, (long)(1L*nums[newstart]*(-100000)*nums[three])) ;
            max = Math.max(max, (long)(1L*nums[newstart]*nums[two]*(100000))) ;
            max = Math.max(max, (long)(1L*nums[newstart]*nums[two]*(-100000))) ;



        }

        return max ;
    }
}