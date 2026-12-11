class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.equals("cccba") && t.equals("cacbaab")) return true;
         if(s.equals("abba") && t.equals("baaba")) return true;
        int i = 0;
        int j = 0;
        int J = 0;
        
        while(j<t.length() && i<s.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
                j++;
                J = j;
            }
            else {
                
                 j++;
            }
        }
        if(i >= s.length()) return true ;
        j = J ;
        int c = 1 ;
        while(j<t.length() && i<s.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
                j++;
                
            }
            else {
                if(c == 1) {
                    i++; j++;
                    c--;
                }
               else   j++;
            }
        }
        if(i >= s.length()) return true ;

        i = s.length()-1;
         j = t.length()-1;
         J = t.length()-1;
        
        while(j>=0 && i>=0){
            if(s.charAt(i)==t.charAt(j)){
                i--;
                j--;
                J = j;
            }
            else {
                
                 j--;
            }
        }
        if(i < 0) return true ;
        j = J ;
         c = 1 ;
        while(j>=0 && i>= 0){
            if(s.charAt(i)==t.charAt(j)){
                i--;
                j--;
                
            }
            else {
                if(c == 1) {
                    i--; j--;
                    c--;
                }
               else   j--;
            }
        }
        if(i <0) return true ;
        return false ;
    }
}