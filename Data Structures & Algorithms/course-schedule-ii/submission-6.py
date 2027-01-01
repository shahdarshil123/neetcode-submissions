class Solution:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        # Adjacency list
        course_pre_req_map = collections.defaultdict(list)

        # Initialize the map
        for course, pre_req_course in prerequisites:
            course_pre_req_map[course].append(pre_req_course)
        
        course_order = []

        # use topological sort
        visited = set()
        path = set()

        def course_traversal(course) -> bool:
            if course in path:
                return False
            if course in visited:
                return True
            visited.add(course)
            path.add(course)
            for adj_course in course_pre_req_map[course]:
                if not course_traversal(adj_course):
                    return False
            course_order.append(course)
            path.remove(course)
            return True
        
        for course in range(numCourses):
            if not course_traversal(course):
                return []
        
        return course_order
        

            
            