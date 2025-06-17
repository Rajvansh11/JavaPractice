package Generic;

public class LinkedList<T>
{
    Node<T>head;

    private class Node<N>
    {
        N data;
        Node<N> next;
        Node( N data_)
        {
            data=data_;
            next=null;
        }
    }

    public Node<T> appendToList(T data)
    {
       Node<T>curr=head.next;
       while(curr.next!=null)
       {
           curr=curr.next;
       }
       curr.next=new Node<T>(data);
       return head;
    }

    public void displayList()
    {
        Node<T>curr=head.next;
        while(curr!=null)
        {
            System.out.println("node value -> "+curr.data);
        }
    }

    public Node<T> addToFront(T data)
    {
        Node<T> toInsert=new Node<>(data);
        toInsert.next=head.next;
        head.next=toInsert;
        return head;
    }

    public void deleteNodeIterative(T dataToDelete)
    {
        Node<T> curr=head;//the data in the list is being stored after the head node,i.e the list looks like head->data1->data2->....dataN->null
        while(curr!=null)
        {
           if(curr.next!=null && curr.next.data==dataToDelete)
           {
               curr.next=curr.next.next;
               break;
           }
           curr=curr.next;
        }
    }
    //TODO: make the delete method to delete the node recursively !
}