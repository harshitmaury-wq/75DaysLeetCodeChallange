class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character, TreeSet<Integer>> hm = new HashMap<>() ;

        for(int i =0; i<t.length(); i++) {
            char c = t.charAt(i) ;

            if(hm.containsKey(c)) hm.get(c).add(i) ;
            else {
                TreeSet<Integer> ts = new TreeSet<>() ;
                ts.add(i) ;
                hm.put(c, ts) ;
            }
        }

        long ans = 0;

        for(int i = 0; i<s.length(); i++) {
            char c = s.charAt(i) ;

            int idx = hm.get(c).first() ;
            hm.get(c).remove(idx) ;

            ans += Math.abs(i-idx) ;
        }


        return ans ;
    }
}