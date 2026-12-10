class Solution {
    public int maximumBeauty(int[] nums, int k) {
        List<int[]> list = new ArrayList<>() ;

        for(int i = 0; i<nums.length; i++) {

            list.add(new int[]{nums[i]-k, 1}) ;
            list.add(new int[]{nums[i]+k, -1}) ;
        }

        Collections.sort(list, (a,b) -> {
            if(a[0] < b[0]) return -1 ;
            else if(a[0] > b[0]) return 1 ;
            else {
                if(a[1] > b[1]) return -1 ;
                else if(a[1] < b[1]) return 1 ;
                else return 0 ;
            }
        }) ;

        int count = 0;
        int ans = 1;

        for(int i = 0; i<list.size(); i++) {
            count += list.get(i)[1] ;
            ans = Math.max(ans, count) ;
        }

        return ans ;
    }
}