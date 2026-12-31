class Solution:
    def findCenter(self, edges: list[list[int]]) -> int:
        common=set(edges[0])
        for i in range(1,len(edges)):
            temp=set(edges[i])
            common=common & temp
        return next(iter(common))