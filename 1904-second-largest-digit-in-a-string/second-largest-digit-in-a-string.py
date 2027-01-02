class Solution:
    def secondHighest(self, s: str) -> int:
        digits=[]
        for ch in s:
            if ch.isdigit():
                i=int(ch)
                if i not in  digits:
                    digits.append(i)
        digits.sort()
        print(digits)
        if len(digits)>=2:
            return digits[-2]
        return -1

