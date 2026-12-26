class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        int[] freq=new int[101];
        for(int x:bulbs)
        {
            freq[x]++;
        }
        for(int i=0;i<101;i++)
        {
            if(freq[i]%2!=0)
                res.add(i);
        }
        return res;
    }
}