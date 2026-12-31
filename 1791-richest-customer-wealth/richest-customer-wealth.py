class Solution:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        maxWealth=0
        for account in accounts:
            maxWealth=max(maxWealth,sum(account))
        return maxWealth