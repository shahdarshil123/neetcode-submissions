/**
 * Definition for singly-linked list.
 * class ListNode {
 *     constructor(val = 0, next = null) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

class Solution {
    /**
     * @param {ListNode} list1
     * @param {ListNode} list2
     * @return {ListNode}
     */
    mergeTwoLists(list1, list2) {
        if(list1 === null && list2 === null){
            return null;
        }
        else if(list1 === null){
            return list2;
        }
        else if(list2 === null){
            return list1;
        }

        const dummy = new ListNode();
        let node = dummy;
        while(list1 !== null && list2 !== null){
            if(list1.val <= list2.val){
                node.next = list1;
                node = list1;
                list1 = list1.next;
            }
            else{
                node.next = list2;
                node = list2;
                list2 = list2.next;
            }
        }

        if(list1 === null){
            node.next =  list2;
        }
        else{
            node.next = list1;
        }

        return dummy.next;
    }

}