/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        // we have a mission we will create copy nodes adjacent to the real nodes tilee end then create randomst will be next then random then movement of the copied  nodes these will go ahead then destroy tehe link from real to copy with a dummy node point to the copy nodes first.
        if(head == null) return head;


        Node curr = head;
        Node next;
// pass one weave the copies to original 

        while(curr != null ){ // contemplate if curr.next!=null should be 
            // this loop will work on creating copies adjacent to the the real nodes
            // we do need to put the dummy next to the first copied later one .
            next = curr.next;
            Node copy = new Node(curr.val);
            curr.next = copy;
            copy.next = next;
            curr = next; // SO NOT USE curr.next.next
        } 

        // step to set randoms . where we will have random value of ranmod node's next randon

        curr = head;
        while(curr != null){
            if(curr.random != null){
            curr.next.random = curr.random.next;
            }

            curr = curr.next.next;

        }


        // we have created a doble list.
        // disconnectin
        Node dummy = new Node(0);
        Node tail = dummy;
        curr = head;

        while(curr != null){
            tail.next = curr.next;
            tail = tail.next;
            curr.next = curr.next.next;
            curr = curr.next;

        }




        return dummy.next; // let the head iof the previous list be .. 

    }
}
