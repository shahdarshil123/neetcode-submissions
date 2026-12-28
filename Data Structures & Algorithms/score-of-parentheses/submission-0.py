class Solution:
    def scoreOfParentheses(self, s: str) -> int:
        curr = 0
        stack = []
        for i in range(len(s)):
            if s[i] == '(':
                stack.append(s[i])
            elif s[i] == ')':
                while stack and stack[-1] != '(':
                    curr += stack.pop()
                stack.pop()
                if curr == 0:
                    stack.append(1)
                else:
                    stack.append(2*curr)
                curr = 0
        
        score = 0
        while stack:
            score += stack.pop()
        
        return score

