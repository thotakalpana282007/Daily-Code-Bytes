import java.util.*;

public class DiagonalMatrixTraversal{
    public int[] findDiagonalOrder(int[][] mat){
        int m=mat.length,n=mat[0].length;
        int[] ans=new int[m*n];
        HashMap<Integer,List<Integer>> map=new HashMap<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!map.containsKey(i+j)){
                    map.put(i+j,new ArrayList<>());
                }
                map.get(i+j).add(mat[i][j]);
            }
        }

        int k=0;
        for(int d=0;d<m+n-1;d++){
            List<Integer> list=map.get(d);
            if(d%2!=0){
                for(int x:list){
                    ans[k++]=x;
                }
            }
            else{
                for(int i=list.size()-1;i>=0;i--){
                    ans[k++]=list.get(i);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int m=sc.nextInt();
        int n=sc.nextInt();

        int[][] mat=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=sc.nextInt();
            }
        }

        Solution obj=new Solution();
        int[] result=obj.findDiagonalOrder(mat);

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}
