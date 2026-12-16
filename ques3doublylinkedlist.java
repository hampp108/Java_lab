import org.w3c.dom.Node;
public class ques3doublylinkedlist{
    public Node insertAtPos(Node head,int p,int x){
        Node temp=head;
        for(int i=0;i<p;i++)temp=temp.next;
        Node n=new Node(x);
        n.next=temp.next;
        n.prev=temp;
        if(temp.next!=null)temp.next.prev=n;
        temp.next=n;
        return head;
    }
} {
    
}
