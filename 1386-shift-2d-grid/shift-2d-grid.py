class Solution:
    def shiftGrid(self, grid: list[list[int]], k: int) -> list[list[int]]:
        nums=[]
        for row in grid:
            nums.extend(row)
        n=len(nums)
        k%=n
        self.reverse_list(0,n-k-1,nums)
        self.reverse_list(n-k,n-1,nums)
        self.reverse_list(0,n-1,nums)
        r,c=len(grid),len(grid[0])
        index=0
        for i in range(r):
            for j in range(c):
                grid[i][j]=nums[index]
                index+=1
        return grid

    def reverse_list(self,l,r,arr):
        while(l<=r):
            arr[l],arr[r]=arr[r],arr[l]
            l+=1
            r-=1
        return arr
        