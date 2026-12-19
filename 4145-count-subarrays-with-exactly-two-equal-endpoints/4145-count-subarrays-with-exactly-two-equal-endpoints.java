class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> hm = new HashSet<>() ;
        int c = 0;
        for(int i = 0; i<nums.length; i++) {
            if(hm.contains(nums[i])) {
                c++ ;
            }
            else hm.add(nums[i]) ;
        }

        return c ;
    }
}