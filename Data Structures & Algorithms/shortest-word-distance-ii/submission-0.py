class WordDistance:

    def __init__(self, wordsDict: List[str]):
        self.words = {}
        for i in range(len(wordsDict)):
            word = wordsDict[i]
            if word not in self.words:
                self.words[word] = []
            self.words[word].append(i)

    def shortest(self, word1: str, word2: str) -> int:
        arr1 = self.words[word1]
        arr2 = self.words[word2]

        i = 0
        j = 0

        shortest = float('inf')
        while i < len(arr1) and j < len(arr2):
            shortest = min(shortest,abs(arr1[i] - arr2[j]))
            if arr1[i] > arr2[j]:
                j += 1
            else:
                i += 1
        
        return shortest
        


# Your WordDistance object will be instantiated and called as such:
# obj = WordDistance(wordsDict)
# param_1 = obj.shortest(word1,word2)


# [1,3,7] [5,6]