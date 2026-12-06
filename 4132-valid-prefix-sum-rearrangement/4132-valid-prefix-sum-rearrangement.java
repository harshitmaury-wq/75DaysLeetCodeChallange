class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        
        Arrays.sort(nums) ;
        long sum = 0;

        for(int i = 0; i<nums.length; i++) {

            sum+=nums[i] ;
            if(sum == k && i == nums.length-1) return new int[0] ;
            if(sum == k) {
                if(nums[i] != nums[nums.length-1]){
                    int temp = nums[i] ;
                    nums[i] = nums[nums.length-1] ;
                    nums[nums.length-1] = temp ;
                    return nums;
                }
                else {
                    if(nums[0] == nums[i]) return new int[0] ;
                    else {
                        int temp = nums[nums.length-1] ;
                        nums[nums.length-1] = nums[0] ;
                        nums[0] = temp ;
                        return nums ;
                    }
                }
            }
           
        }

        if(sum == k) return new int[0] ;
        return nums;
    }
}