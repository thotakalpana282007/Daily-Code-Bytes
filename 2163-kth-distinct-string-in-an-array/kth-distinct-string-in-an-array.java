class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> freq=new LinkedHashMap<>();
        for(String s:arr)
        {
            freq.put(s,freq.getOrDefault(s,0)+1);
        }
        int j=1;
        for(String key:freq.keySet())
        {
            if(freq.get(key)==1)
            {
                if(j==k)
                    return key;
                j+=1;
            }
        }
        return "";
    }
}