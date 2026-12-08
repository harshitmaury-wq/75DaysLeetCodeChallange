class Solution {
    public int minOperations(int[] nums) {
        
        HashMap<Integer, Integer> par = new HashMap<>() ;
        HashMap<Integer, Integer> rank = new HashMap<>() ;

        for(int i = 0; i<nums.length; i++) {par.put(nums[i], nums[i] ) ; rank.put(nums[i],0) ;} 
        int ans = 0;
        int i = 0; 
        int j = nums.length-1 ;

        while(i < j) {
            int a = find(par, nums[i]) ;
            int b = find(par, nums[j]) ;

            if(a == b) {i ++; j--; } 
            else {
                ans++ ;
                if(rank.get(par.get(a)) > rank.get(par.get(b))) {
                    par.put(par.get(b),par.get(a));
                    
                }
                else if (rank.get(a) < rank.get(b)) par.put(par.get(a),par.get(b)) ;
                else {
                    rank.put(par.get(a), rank.get(par.get(a))+1)  ;
                    par.put(par.get(b) ,par.get(a) );
                }
                i++; j--;
            }

        }

        return ans ;
    }

    int find(HashMap<Integer, Integer> par, int a) {
        if(par.get(a) == a) return par.get(a) ;

        int t = find(par, par.get(a)) ;
        par.put(a, t) ;
        return t;
    }
}