class Solution:
    def shareCandies(self, candies: List[int], k: int) -> int:
        if len(candies) == 0 or k > len(candies): 
            return 0
        
        map = {}
        for i in range(len(candies)):
            map[candies[i]] = map.get(candies[i], 0) + 1
        
        left = 0
        for right in range(k):
            map[candies[right]] -= 1
            if map[candies[right]] == 0:
                del map[candies[right]]
        
        result = len(map)
        n = len(candies)
        for right in range(k, n):
            map[candies[right]] -= 1
            if map[candies[right]] == 0:
                del map[candies[right]]
            
            map[candies[left]] = map.get(candies[left], 0) + 1
            left += 1

            result = max(result, len(map))
        
        return result

            
            
