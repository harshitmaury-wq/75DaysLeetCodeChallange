class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        
        if(n == 1) {
            List<Integer> t = new ArrayList<>() ;
            t.add(0); return t ;
        }

        int[] deg = new int[n] ;

        List<List<Integer>> list = new ArrayList<>() ;
        for(int i = 0; i<n; i++) list.add(new ArrayList<>()) ;

        for(int i = 0; i<edges.length; i++) {
            list.get(edges[i][0]).add(edges[i][1]) ;
            list.get(edges[i][1]).add(edges[i][0]) ;
            deg[edges[i][0]]++;
            deg[edges[i][1]]++;
        }

        Queue<Integer> q = new LinkedList<>() ;

        for(int i = 0; i<n; i++) {
            if(deg[i] == 1) q.add(i) ;
        }

        while(n>2){
            int m = q.size(); 
            n -= m ;

            while(m > 0) {
                int node = q.remove() ;
                m--;
                for(int i = 0; i<list.get(node).size(); i++) {
                    deg[list.get(node).get(i)]--;
                    if(deg[list.get(node).get(i)] == 1) {q.add(list.get(node).get(i)) ;}
                }
            }
        }

        List<Integer> li = new ArrayList<>() ;

       
        

        while(!q.isEmpty()) li.add(q.remove()) ;


        return li ;
    }
}