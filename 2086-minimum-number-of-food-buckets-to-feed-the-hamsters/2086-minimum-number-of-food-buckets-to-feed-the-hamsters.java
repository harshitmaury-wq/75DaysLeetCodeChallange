class Solution {
    public int minimumBuckets(String hm) {
        StringBuilder hamster = new StringBuilder() ;
        hamster.append(hm) ;
        for(int i =1 ; i<hamster.length()-1; i++) {
            if(hamster.charAt(i) == 'H' && hamster.charAt(i-1) == 'H' && hamster.charAt(i+1) == 'H') return -1 ;
        }

        int h = 0 ;
        for(int i = 0; i<hamster.length(); i++) {
            if(hamster.charAt(i) == 'H') h++ ;
        }
        if(hamster.length() == h) return -1 ;

        if(hamster.charAt(0) == 'H' && hamster.charAt(1) == 'H') return -1 ;
        int n = hamster.length()-1 ;

        if(hamster.charAt(n) == 'H' && hamster.charAt(n-1) == 'H') return -1 ;


        int b = 0 ;

        for(int i = 0; i<hamster.length(); i++) {
            if(hamster.charAt(i) == 'H') {
                
                if(i == 0 ) {hamster.setCharAt(i+1, 'b') ; b++; }
                else if(i==n) {
                    if(hamster.charAt(i-1) == 'b') continue ;
                    else {hamster.setCharAt(i-1, 'b') ; b++; } 
                }
                else {

                    if(hamster.charAt(i-1) == 'b' || hamster.charAt(i+1) == 'b') continue;

                    else {
                        if(hamster.charAt(i+1) == 'H') {hamster.setCharAt(i-1, 'b'); b++; }
                        else {hamster.setCharAt(i+1, 'b'); b++; }
                    }

                }
            }
        }

        return b ;

    }
}