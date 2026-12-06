class Solution {
    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder() ;
        StringBuilder ans = new StringBuilder() ;

        int last = 0;
        for(int i = 0; i<s.length(); i++) {
            if(s.charAt(i) == '#') {
                String st = sb.toString() ;
                sb.setLength(0) ;
                i++;
                while(i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                    sb.append(s.charAt(i)) ; i++ ;
                }
                ans.append(fun(st, Integer.parseInt(sb.toString()))) ;
                ans.append(' ') ;
                sb.setLength(0) ;
            }
            else {
                sb.append(s.charAt(i)) ;
            }
        }

        ans.setLength(ans.length() -1) ;
        return ans.toString() ;

    }
    String fun(String s, int n) {
        n = n%26 ;
        StringBuilder sb = new StringBuilder();
        for(int i =0 ; i<s.length(); i++) {
            char c = s.charAt(i) ;
            int off = 'a' + ((c - 'a' + 26 - n )%26) ;
            sb.append((char)off) ;
        }
        return sb.toString() ;
    }
}