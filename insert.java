class Node{
    Node next;
    int val;
}
public static Node insert(Node head, int val, int pos) {

    Node newNode = new Node(val);

    if (pos == 1) {
        newNode.next = head;
        head = newNode;
        return head;
    }

    Node temp = head;

    for (int i = 1; i < pos - 1 && temp != null; i++) {
        temp = temp.next;
    }
    if (temp == null) {
        return head;
    }
    newNode.next = temp.next;
    temp.next = newNode;

    return head;
} 
    

