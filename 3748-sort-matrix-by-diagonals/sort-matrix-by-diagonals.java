class Solution {
    public int[][] sortMatrix(int[][] grid) {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        int n=grid.length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                int key=i-j;
                if(!map.containsKey(key))
                {
                    map.put(key,new ArrayList<>());
                }
                map.get(key).add(grid[i][j]);
            }
        }
        for(Map.Entry<Integer,List<Integer>> entry:map.entrySet())
        {
            List<Integer> list=entry.getValue();
            if(entry.getKey()>=0)
            {
                list.sort(Collections.reverseOrder());
            }
            else
            {
                Collections.sort(list);
            }
        }
        HashMap<Integer,Integer> index=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                int key=i-j;
                grid[i][j]=map.get(key).get(index.getOrDefault(key,0));
                index.put(key,index.getOrDefault(key,0)+1);
            }
        }
        return grid;
    }
}