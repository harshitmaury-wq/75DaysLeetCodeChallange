class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> hs = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0; i<bulbs.size(); i++){
            if(hs.contains(bulbs.get(i))) hs.remove(bulbs.get(i));
            else hs.add(bulbs.get(i));
        }
        for(Integer i: hs){
            list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}