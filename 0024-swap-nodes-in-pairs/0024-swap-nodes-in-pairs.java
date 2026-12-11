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
    public ListNode swapPairs(ListNode head) {
        if(head == null) return null;
        if(head.next == null) return head;
        ListNode dummy=head;
        List<ListNode> nodes=new ArrayList<ListNode>();
        while(dummy != null){
            nodes.add(dummy);
            dummy=dummy.next;
        }
        for(int i=0;i+1<nodes.size();i+=2){
            ListNode temp=nodes.get(i);
            nodes.set(i,nodes.get(i+1));
            nodes.set(i+1,temp);
        }
        for(int i=0;i<nodes.size()-1;i++){
            nodes.get(i).next=nodes.get(i+1);
        }
        nodes.get(nodes.size()-1).next = null;
        return nodes.get(0);



























        // ListNode dummy1=head;
        // ListNode first=dummy1;
        // ListNode dummy2=head.next;
        // ListNode second=dummy2;
        // while(dummy2.next != null){
        //     dummy1.next=dummy1.next.next;
        //     dummy1=dummy1.next;
        //     dummy2.next=dummy2.next.next;
        //     dummy2=dummy2.next;
        // }
        // dummy1.next=null;
        // //return first;
        // ListNode ansr=new ListNode(1);
        // ListNode nextdummy1=dummy1.next;
        // ListNode nextdummy2=dummy2.next;
        // while(dummy1 != null && dummy2 != null){
        //     ListNode nextdummy1=dummy1.next;
        //     ListNode nextdummy2=dummy2.next;
        //     ansr.next=dummy2.next;

        // }

        
      
    }
}