# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        # 1000 + 899 -> [0,0,0,1] [9,9,8]
        # Initialize the variables below:
        total = 0
        carry = 0

        dummy = ListNode()
        curr = dummy

        while l1 or l2:
            if l1:
                v1 = l1.val
            else:
                v1 = 0

            if l2:
                v2 = l2.val
            else:
                v2 = 0
            
            total = v1 + v2 + carry
            if total >= 10:
                total -= 10
                carry = 1
            else:
                carry = 0
            
            node = ListNode(total)
            curr.next = node
            curr = node

            if l1:
                l1 = l1.next
            if l2:
                l2 = l2.next
        
        if carry:
            curr.next = ListNode(1)
        
        return dummy.next

        
        

        

            
