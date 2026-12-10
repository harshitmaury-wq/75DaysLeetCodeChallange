class Solution {
    StringBuilder sb = new StringBuilder() ;
    public String[] largestString(int[] nums) {
        

        String[] arr = new String[nums.length] ;

        for(int i = 0; i<nums.length; i++) {
            fun(nums[i],0) ;
            arr[i] = sb.toString() ;
            sb.setLength(0) ;
        }

        return arr ;
    }

    void fun(int n, int step) {
        if(n == 1) {
            appendChar(step) ;
            return ;
        }

        fun(n/2, step+1) ;
        if(n % 2 == 1) appendChar(step) ;
    }
    void appendChar(int step) {
    if(step >= 25) {
        int count = (int)Math.pow(2, step - 25);

        while(count-- > 0) {
            sb.append('z');
        }
    } else {
        sb.append((char)('a' + step));
    }
}
}