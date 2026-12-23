class Solution {
    public int[][] diagonalSort(int[][] mat) {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        int m=mat.length,n=mat[0].length;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                int key=i-j;
                if(!map.containsKey(key))
                    map.put(key,new ArrayList<>());
                map.get(key).add(mat[i][j]);
            }
        }
        for(List<Integer> list:map.values())
        {
            Collections.sort(list);
        }
        HashMap<Integer,Integer> index=new HashMap<>();
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                int key=i-j;
                int id=index.getOrDefault(key,0);
                mat[i][j]=map.get(key).get(id);
                index.put(key,id+1);
            }
        }
        return mat;
    }
}