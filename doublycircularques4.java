import org.w3c.dom.Node;

public class doublycircularques4 {
    public Node deleteNode(Node head,int x){
        if(head==null)return null;
        Node temp=head;
        if(x==1){
            head=head.next;
            if(head!=null)head.prev=null;
            return head;
        }
        for(int i=1;i<x;i++)temp=temp.next;
        temp.prev.next=temp.next;
        if(temp.next!=null)temp.next.prev=temp.prev;
        return head;
    }
}

