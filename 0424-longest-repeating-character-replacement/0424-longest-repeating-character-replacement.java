class Solution {
    public int characterReplacement(String s, int k) {
        
        int max = 0 ;
        int ans = 1; 
        int i = 0; 
        int j = 0; 
        int[] arr = new int[26] ;


        while(j<s.length()) {
            char c = s.charAt(j) ;
            arr[c-'A'] ++;

            max = Math.max(max, arr[c-'A']) ;

            if(j-i+1 - max > k){
                arr[s.charAt(i)-'A'] -- ;
                i++;
                max = 0;
            }

            ans = Math.max(ans, j-i+1) ;
            j++ ;
        }

        return ans ;
    }
}