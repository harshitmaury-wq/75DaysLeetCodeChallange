class Solution {
    public int minLights(int[] lights) {
        int[] arr = new int[lights.length] ;

        for(int i =0 ; i<lights.length; i++) {
            if(lights[i] ==0) continue ;

            int l =  i-lights[i] ;
            int r = i + lights[i] ;

            arr[l < 0 ? 0 : l] += 1 ;
            if(r+1 < lights.length) arr[r+1] += -1 ; 
        }

        for(int i = 1; i<arr.length; i++) {
            arr[i] = arr[i] += arr[i-1] ;
        }

        int n = 0;

        int i = 0;

        while(i < arr.length) {
            if(arr[i] == 0) {
                n++ ;
                i+=3 ;
            }

            else {
                i++ ;
            }
        }

        return n;
    }
}