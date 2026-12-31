class Solution:
    def maxEvents(self, events: List[List[int]]) -> int:
        
        events.sort(key = lambda x: x[0])
        heap  = []

        day = events[0][0]
        i = 0
        
        count = 0
        while heap or i < len(events):
            if not heap and i < len(events):
                day = max(day, events[i][0])
            while i < len(events) and events[i][0] <= day:
                heapq.heappush(heap, events[i][1])
                i += 1
            while heap and heap[0] < day:
                heapq.heappop(heap)
            if heap and heap[0] >= day:
                heapq.heappop(heap)
                count += 1
            day += 1
        
        return count