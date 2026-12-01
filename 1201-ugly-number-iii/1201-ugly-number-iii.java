class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

    
        long s = 1 ;
        long e = 100000000000000L ;
        long ans = -1 ; 
        while(s <= e) {
            long mid = s + (e- s) / 2 ;

            long ba = 0, bb = 0, bc = 0;

            
                ba = mid/a;

                bb = mid/b ;
                long lcmbb = (1L*a*b)/gcd(a, b) ;
                long l = mid/lcmbb ;
                bb -= l; 

                bc = mid/c ;
                long i = (1L*c*a) / gcd(a,c) ;
                long ii = mid/i;
                long j = (1L*c*b) / gcd(c,b) ;
                long jj = mid/j;
                long k = (1L*i*b) / gcd(i,b) ;
                long kk = mid/k ;
                bc -= ii ;
                bc -= jj;
                bc += kk ;
                

               
            
            long sum = ba + bb + bc ;
            
            if(sum < n) s = mid + 1 ;
            else {ans = mid ; e = mid - 1 ; }
        }

        return (int)ans;
    }
    long gcd (long a , long b) {
        if(b == 0) return a ;
        
        return gcd(b, a%b) ;
    }
}