class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        
        int[] left = new int[s.length()] ;
        int[] right = new int[s.length()] ;
        Arrays.fill(left, Integer.MAX_VALUE ) ;
        Arrays.fill(right, -1 ) ;

        int i = 0; 
        int j = 0;

        while(i < s.length() && j < t.length()) {
            if(s.charAt(i) == t.charAt(j)) {
                left[i] = j+1 ;
                i++; 
                j++;
            }
            else j++ ;
        }

        i = s.length()-1 ; 
        j = t.length()-1 ;

        while(i >= 0  && j >= 0) {
            if(s.charAt(i) == t.charAt(j)) {
                right[i] = j-1 ;
                i--; 
                j--;
            }
            else j-- ;
        }


        for (i = 0; i < s.length(); i++) {
        int leftFree = (i - 1 >= 0) ? left[i - 1] : 0;
        int rightFree = (i + 1 < s.length()) ? right[i + 1] : t.length() - 1;
    
        if (leftFree <= rightFree) {
        return true;
        }
    }

        return false ;
    }
}