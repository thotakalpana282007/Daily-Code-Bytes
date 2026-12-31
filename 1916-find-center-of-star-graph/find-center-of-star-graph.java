class Solution {
    public int findCenter(int[][] edges) {
        // int[] first_edge=edges[0];
        // int[] second_edge=edges[1];
        // return (first_edge[0]==second_edge[0] || first_edge[0]==second_edge[1])
        // ? first_edge[0] : first_edge[1];

     return (edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1])
      ? edges[0][0] : edges[0][1];
    }
}