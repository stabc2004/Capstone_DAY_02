//uses floyed's algorithm to detect cycle.
//cycle detection and remove

//this node class representing the single node in our linkedList.
class Node_SIT
{
    int data;
    Node_SIT next;

    Node_SIT(int data){
        this.data=data;
        this.next=null;
    }
}

public class SIT_202 {
    public static void main(String[] args)
    {
        Node_SIT head=new Node_SIT(10);

        head.next = new Node_SIT(20);
        head.next.next = new Node_SIT(30);
        head.next.next.next = new Node_SIT(40);
        head.next.next.next.next = new Node_SIT(50);

        // node 50 points back to the node 20.
        head.next.next.next.next.next = head.next;
        boolean hasCycle=detectCycle(head);
        printList(head);
    }
    static boolean detectCycle(Node_SIT head)
    {
        Node_SIT slow=head;
        Node_SIT fast=head;
        while (fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;


            if (slow == fast) //thi point is called the meeting point
            {
                //we detected the cycle.
                removeCycle(head, slow);
                return true;
            }
        }
        return false;
    }
    static void removeCycle(Node_SIT head,Node_SIT meetingPoint)
    {
        Node_SIT start=head;

        while(start.next!=meetingPoint.next)
        {
            start=start.next;
            meetingPoint=meetingPoint.next;

        }
        meetingPoint.next=null;
    }

    static void printList(Node_SIT head)
    {
        Node_SIT current=head;
        while(current!=null)
        {
            System.out.println(current.data+" ");
            current=current.next;

        }
    }
}
