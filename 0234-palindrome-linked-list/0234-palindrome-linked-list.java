/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        Stack<Integer> st = new Stack();
        ListNode fast = head, slow = head;
        while(fast != null && fast.next != null){
            st.add(slow.val);
            fast = fast.next.next;
            slow = slow.next;
        }
        if (fast != null) {
            slow = slow.next;
        }
        
        while(!st.isEmpty()){
            if(slow.val != st.peek()){
                return false;
            }
            slow = slow.next;
            st.pop();
        }
        return true;
    }
}