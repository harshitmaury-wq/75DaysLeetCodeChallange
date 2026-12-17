class Solution {
    public int maxWidthRamp(int[] nums) {
        
        int[] sufmax = new int[nums.length] ;

        sufmax[nums.length-1] = nums[nums.length-1] ;

        for(int i = nums.length-2; i>=0; i--) sufmax[i] = Math.max(nums[i], sufmax[i+1] ) ;

        int max = 0 ;
        for(int i = 0; i<nums.length; i++) {
            
            int temp = bs(sufmax, i+1, nums.length-1, nums[i]) ;

            max = Math.max(max , temp-i) ;
        }

        return max ;
    }

    int bs(int[] arr , int s, int e, int t) {
        int ans= -1;

        while(s<=e) {
            int mid = s+ (e - s) / 2 ;

            if(arr[mid] >= t) {ans = mid ; s = mid + 1 ;}
            else e = mid - 1;
        }


        return ans ;
    }
}