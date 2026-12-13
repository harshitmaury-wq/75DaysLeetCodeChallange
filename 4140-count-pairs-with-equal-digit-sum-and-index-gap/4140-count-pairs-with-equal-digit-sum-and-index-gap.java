class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Integer> hm = new HashMap<>() ;

        for(int i = d; i<nums.length; i++) {
            int ds = fun(nums[i]) ;
            if(hm.containsKey(ds)) hm.put(ds, hm.get(ds)+1) ;
            else hm.put(ds, 1) ;
        }

        long ans = 0 ;

        int i = 0; int j = d;

        while(j < nums.length) {
            int ds = fun(nums[i]) ;
            if(hm.containsKey(ds)) ans += hm.get(ds) ;

            i++;
            int nds = fun(nums[j]) ;
            hm.put(nds, hm.get(nds)-1 ) ;
            if(hm.get(nds) == 0) hm.remove(nds) ;
            j++ ;
        }
        return ans ;
    }
    int fun(int n) {
        int s = 0;
        while(n > 0) {
            int rem = n%10 ;
            n/=10;
            s+=rem ;
        }
        return s; 
    }
}