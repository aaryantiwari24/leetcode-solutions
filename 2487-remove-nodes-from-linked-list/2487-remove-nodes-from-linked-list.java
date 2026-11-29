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
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> st= new Stack();
        ListNode t=head.next;
        st.push(head);
        while(t!=null){
            while(t.val>st.peek().val){
                st.pop();
                if(st.isEmpty()) break;
           }
           st.push(t);
           t=t.next;
        }
        ListNode temp= null;
        
        while(!st.isEmpty()){
            ListNode top=st.peek();
            st.pop();
            top.next=temp;
            temp=top;
        }
        return temp;
    }
}