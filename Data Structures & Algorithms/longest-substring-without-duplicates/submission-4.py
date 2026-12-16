class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        #Initialize variables below
        result = 0
        charSet = set()
        left = 0
        for right in range(len(s)):
            while left < right and s[right] in charSet:
                charSet.remove(s[left])
                left += 1
            charSet.add(s[right])
            result = max(result, right-left+1)
        
        return result
        
            
