class Solution {
    public long repairCars(int[] ranks, int cars) {
        
        long e = 100000000000000L ;
        long s = 1 ;
        long ans = -1 ;

        while(s <= e) {
            long mid = s + (e - s) / 2 ;

            long n = 0;
            for(int i = 0; i<ranks.length; i++) {
                n += Math.floor(Math.sqrt(mid/ranks[i])) ;
            }

            if(n >= cars) {ans = mid ; e= mid -1 ;}
            else s= mid + 1;
        }

        return ans ;
    }
}