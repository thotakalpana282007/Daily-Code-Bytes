from collections import Counter
class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        counter=Counter(arr)
        j=1
        for i in counter:
            if counter[i]==1:
                if j==k:
                    return i
                j+=1
        return ""