public class Main {
    static ListNode link(int[] vals){
        ListNode head = new ListNode();
        ListNode tail = head;
        for (int val : vals){
            tail.next = new ListNode(val);
            tail = tail.next;
        }
        return head.next;
    }

    static void printList(ListNode head) {
    if (head == null){
        System.out.println("[]");
        return;
    }
    System.out.print("[");
    for (ListNode n = head; n != null; n = n.next) {
        System.out.print(n.val);
        if (n.next != null){
            System.out.print(", ");
        }
        else{
            System.out.println("]");
        }
    }
    }

    public static void main(String[] args){
        // === Example 1 ===
        int[] list11 = {1, 2, 4};
        int[] list12 = {1, 3, 4}; 
        ListNode example11 = link(list11);
        ListNode example12 = link(list12);

        Solution solution1 = new Solution();
        ListNode merged1 = solution1.mergeTwoLists(example11, example12);

        Main.printList(merged1);
        
        // === Example 2 ===
        int[] list21 = {};
        int[] list22 = {};
        ListNode example21 = link(list21);
        ListNode example22 = link(list22);
        
        Solution solution2 = new Solution();
        ListNode merged2 = solution2.mergeTwoLists(example21, example22);
        
        Main.printList(merged2);

        // === Example 3 ===
        int[] list31 = {};
        int[] list32 = {0};
        ListNode example31 = link(list31);
        ListNode example32 = link(list32);

        Solution solution3 = new Solution();
        ListNode merged3 = solution3.mergeTwoLists(example31, example32);
        
        Main.printList(merged3);
    }
}
