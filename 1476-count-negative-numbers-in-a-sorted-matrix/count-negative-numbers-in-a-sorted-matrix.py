class Solution:
    def countNegatives(self, grid: list[list[int]]) -> int:
        count=0
        m,n=len(grid),len(grid[0])
        r,c=0,n-1
        while r<m and c>=0:
            if grid[r][c]<0:
                count+=m-r
                c-=1
            else:
                r+=1
        return count