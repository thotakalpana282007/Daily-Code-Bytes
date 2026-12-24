class Solution:
    def kWeakestRows(self, mat: list[list[int]], k: int) -> list[int]:
        map={}
        m,n=len(mat),len(mat[0])
        for i in range(m):
            map[i]=sum(mat[i])
        sort_map=sorted(map.items(),key=lambda x:x[1])
        res=[]
        for i,v in sort_map[:k]:
            res.append(i)
        return res


