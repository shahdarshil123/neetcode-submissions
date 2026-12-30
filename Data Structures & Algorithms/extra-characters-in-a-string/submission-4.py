class Solution:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        
        memo = {}

        def dfs(i):
            if i == len(s):
                return 0
            if i in memo:
                return memo[i]
            minChar = float('inf')
            for word in dictionary:
                if s[i:i+len(word)] == word:
                    minChar = min(minChar, dfs(i+len(word)))
            minChar = min(minChar, 1 + dfs(i+1))
            memo[i] = minChar
            return memo[i]
        
        return dfs(0)

            
            
            