class Solution {
    public long extremumRatioSum(int[] nums) {
        List<Integer> list = new ArrayList<>() ;
        int last = nums[0] ;

        int c = 0 ;
        for(int i = 0; i<nums.length; i++) {
            if(nums[i] == last) {
                c++ ;
            }
            else {
                list.add(c) ;
                c = 1 ;
                last = nums[i] ;
            }
        }
        list.add(c) ;

        long s = 0 ;

        for(int i= 0 ; i<list.size(); i++) {
            int n = list.get(i) ;

            if(n%2 == 1) {
               long m = (long)1L*((n+1)/2)*n ;
               s+=m;
            }
            else {
                long m = (long)(1L*(n/2)*(n+1)) ;
                s+=m;
            }
        }

        return s ;
    }
}