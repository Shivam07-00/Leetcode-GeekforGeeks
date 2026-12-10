/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        int c1 = 0;
        int c2 = 0;
        while(temp1!=null){
            c1++;
            temp1 = temp1.next;
        }
        while(temp2!=null){
            c2++;
            temp2 = temp2.next;
        }
        temp1 = headA;
        temp2 = headB;

        if(c1>c2){
            for(int i=1;i<=(c1-c2);i++){
                temp1 = temp1.next;
            }
        }
        else if(c2>c1){
            for(int i=1;i<-(c2-c1);i++){
                temp2 = temp2.next;
            }
        }

        while(temp1!=null){
            if(temp1 == temp2){
                return temp1;
            }
            else{
                temp1 = temp1.next;
                temp2 = temp2.next;
            }
        }

        return null;

        
    }
}