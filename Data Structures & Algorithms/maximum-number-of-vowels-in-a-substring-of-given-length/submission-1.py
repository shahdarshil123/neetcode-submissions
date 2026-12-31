class Solution:
    def maxVowels(self, s: str, k: int) -> int:
        left = 0
        curr_count = 0
        result = 0
        vowels = set(['a','e','i','o','u'])
        for right in range(len(s)):
            if s[right] in vowels:
                curr_count += 1
            if right - left + 1 > k:
                if s[left] in vowels:
                    curr_count -= 1
                left += 1
            result = max(curr_count, result)
        
        return result
    
