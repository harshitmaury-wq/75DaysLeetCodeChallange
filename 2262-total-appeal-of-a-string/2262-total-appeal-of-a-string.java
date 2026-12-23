class Solution {
    public long appealSum(String s) {
        int n = s.length() ;

        int[] arr = new int[26] ;
        Arrays.fill(arr, -1) ;

        long ans = 0 ;
        for(int i = 0; i<n; i++) {
            if(arr[s.charAt(i)-'a'] == -1)
            {
                ans += (1L*(i+1)*(n-i)) ;
                arr[s.charAt(i)-'a'] = i ;
            }
            else 
            {
                ans += (1L*(i-arr[s.charAt(i)-'a'])*(n-i) ) ;
                arr[s.charAt(i)-'a'] = i ;
            }
        }

        return ans;
    }
}