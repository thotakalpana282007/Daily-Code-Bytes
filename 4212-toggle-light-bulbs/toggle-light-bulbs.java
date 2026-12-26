class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new TreeSet<>();
        for(int x:bulbs)
        {
            if(!set.add(x))
                set.remove(x);
        }
        return new ArrayList<>(set);
    }
}