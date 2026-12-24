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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null && list2 == null){
            return null;
        }
        ArrayList<Integer> arr = new ArrayList<>();
        while(list1!=null && list2!=null){
            if(list1.val <= list2.val){
                arr.add(list1.val);
                list1 = list1.next;
            }else{
                arr.add(list2.val);
                list2 = list2.next;
            }
        }
        while(list1!=null){
            arr.add(list1.val);
            list1= list1.next;
        }
        while(list2!=null){
            arr.add(list2.val);
            list2 = list2.next;
        }
      ListNode dummy = new ListNode(0);
ListNode tail = dummy;

for (int val : arr) {
    tail.next = new ListNode(val);
    tail = tail.next;
}

return dummy.next;
    }
}