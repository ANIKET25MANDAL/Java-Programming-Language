public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;

        }

    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){
        //Step 1->   create new node
        Node newNode=new Node(data);
        size++;
          if(head==null){
            head=tail=newNode;
            return;
          }
      
        //Step 2->   new Node's next=head
        newNode.next=head;  //This is the step of linking a linked list

        //Step 3->   head=newNode
        head=newNode;

    }
    public void addLast(int data){
        //Step 1->   create new node
        size++;
        Node newNode=new Node(data);
          if(head==null){                  //by convational my head==null then we consider my LinkedList is empty
            head=tail=newNode;
            return;
          }
      
        //Step 2->   tail.next=newNode
        tail.next=newNode;  //This is the step of linking a linked list

        //Step 3->   tail=newNode
        tail=newNode;
    }
    public void print(){
        if (head==null) {
            System.out.println("My LinkedList is empty");
            return;
        }
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public void add(int idx,int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while (i<idx-1) {
            temp=temp.next;
            i++;
        }
        //i=idx-1;    temp->prev
        newNode.next=temp.next;
        temp.next=newNode;

    }

public int removeFirst(){
    if(size==0){
        System.out.println("My LinkedList is empty");
        return Integer.MIN_VALUE;
    }
    else if(size==1){
        int val=head.data;
        head=tail=null;
        size=0;
        return val;

    }
    int val=head.data;
    head=head.next;
    size--;
    return val;
}

public int removeLast(){
    if(size==0){
        System.out.println("My linked list is empty");
        return Integer.MIN_VALUE;
    }
    else if(size==1){
          int val=head.data;
          head=tail=null;
          size=0;
          return val;
    }
    //previous: i = size-2;
    Node prev=head;
    for(int i=0;i<size-2;i++){
       prev=prev.next;
    }
    int val=prev.next.data;   //tail.data
    prev.next=null;
    tail=prev;
    size--;
    return val;
}
                        // public static void main(String[] args) {
                        //     LinkedList ll=new LinkedList();
                        //     ll.addFirst(2);
                        //     ll.addFirst(1);
                        //     ll.addLast(3);
                        //     ll.addLast(4);
                        //     ll.add(2, 9);
                        //     ll.print();
                        //     System.out.println();
                        //     System.out.println(ll.size);
                        //     ll.removeFirst();
                        //     ll.print();
                        //     System.out.println();
                        //     ll.removeLast();
                        //     ll.print();
                        //     System.out.println();
                        //     System.out.println(ll.size);
                        // }

public int iterativeSearch(int key){
    Node temp=head;
    int i=0;
    while(temp!=null){
        if (temp.data==key) {   //key found
            return i;
        }
        temp=temp.next;
        i++;
    }

    //if key not found
return -1;
}
public int helper(Node head,int key){
   if(head==null){
    return -1;
   }
   if(head.data==key){
    return 0;
   }
   int idx=helper(head.next, key);
   if(idx==-1){
    return -1;
   }
   return idx+1;
}
public int recursiveSearch(int key){
    return helper(head, key);

}

public void reverse(){
    Node previous=null;
    Node current=tail=head;
    Node next;

    while (current!=null) {
        next=current.next;
        current.next=previous;
        previous=current;
        current=next;
    }
    head=previous;
}

public void deleteNthfromEnd(int n){
    //calculate size of my linked list
    int sz=0;
    Node temp=head;
    while (temp!=null) {
        temp=temp.next;
        sz++;
    }

    if (n==sz) {
        head=head.next; //remove First
        return;
    }

    //size-n
    int i=1;
    int iToFind=sz-n;
    Node pre=head;
    while (i<iToFind) {
        pre=pre.next;
        i++;
    }
    pre.next=pre.next.next;
    return;
}


//Slow-Fast Approach
public Node findMid(Node head){
    Node slow=head;
    Node fast=head;
    while (fast!=null && fast.next!=null) {
        slow=slow.next; //+1
        fast=fast.next.next;  //+2
    }
    return slow;   //slow is my midNode 

}

public boolean checkPalindrome(){
    if(head==null || head.next==null){
        return true;
    }
    //step1- find mid
         Node miNode=findMid(head);
    //step2- reverse 2nd half
        Node prev=null;
        Node curr=miNode;
        Node next;
        while (curr!=null) {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node right=prev;   //right half head
        Node left=head;

    //step3- check left half and right half
        while (right!=null) {
            if (left.data!=right.data) {
                return false;
            }
            left=left.next;
            right=right.next;
        }
  return true;
}

public  static boolean isCycle(){    //Floyd's Cycle Finding Algorithm 
    Node slow=head;
    Node fast=head;
    while (fast!=null && fast.next!=null) {
        slow=slow.next;  //+1
        fast=fast.next.next;  //+2
        if (slow==fast) {    //cycle of a linked list exist 
          return true;
        }
    }
    return false;      //cycle of a linked list doesn't exist 
}


public static void removeCycle(){
    //detect cycle
       Node slow=head;
       Node fast=head;
       boolean cycle=false;
       while (fast!=null && fast.next!=null) {
           slow=slow.next;
           fast=fast.next.next;
           if (slow==fast) {
               cycle=true;
               break;
           }
       }
       if (cycle==false) {
          return;
       }
    //find meeting point
        slow=head;
        Node previous=null;     //last node will be stored in my previous
        while (slow!=fast) {
            previous=fast;
            slow=slow.next;
            fast=fast.next;
        }

    //remove cycle->  last.next=null
       previous.next=null;
}

private Node getMid(Node head){
    Node slow=head;
    Node fast=head.next;
    while (fast!=null && fast.next!=null) {
         slow=slow.next;
         fast=fast.next.next;
    }
    return slow;  //because my slow becomes mid
}

private Node merge(Node head1,Node head2){
      Node mergedLL=new Node(-1);
      Node temp=mergedLL;
      while (head1!=null && head2!=null) {
        if (head1.data<=head2.data) {
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        else{
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
      }
      while (head1!=null) {
         temp.next=head1;
         head1=head1.next;
         temp=temp.next;
      }
      while (head2!=null) {
        temp.next=head2;
        head2=head2.next;
        temp=temp.next;
      }
  return mergedLL.next;    
}

//Merge sort on a linkedlist
public Node mergeSort(Node head){
    if (head==null || head.next==null) {
        return head;
    }
    //find mid
            Node mid=getMid(head);
    //left and right half arrry merge sort
            Node rightHead=mid.next;
            mid.next=null;
            Node newLeft=mergeSort(head);
            Node newRight=mergeSort(rightHead);
            
    //merging left and right half array in assending order
           return merge(newLeft,newRight);

}

public void zigZag(){
      //find mid
            Node slow=head;
            Node fast=head.next;
            while (fast!=null && fast.next!=null) {
                slow=slow.next;
                fast=fast.next.next;
            }
            Node mid=slow;
      //reverse 2nd half
           Node curr=mid.next;
           mid.next=null;
           Node prev=null;
           Node next;
           while (curr!=null) {
             next=curr.next;
             curr.next=prev;
             prev=curr;
             curr=next;
           }

           Node left=head;
           Node right=prev;
           Node nextL,nextR;

      //alteranate merg(zigZag merge)
       while (left!=null && right!=null) {
           nextL=left.next;
           left.next=right;
           nextR=right.next;
           right.next=nextL;


           //update
           left=nextL;
           right=nextR;
       }
}
 public static void main(String[] args) {
    //LinkedList ll=new LinkedList();
                            // ll.addFirst(2);
                            // ll.addFirst(1);
                            // ll.addLast(4);
                            // ll.addLast(5);
                            // ll.add(2, 3);
                            // ll.print();
                            //             // System.out.println(ll.recursiveSearch(3));
                            //             // System.out.println(ll.recursiveSearch(10));

                            //             // ll.reverse();
                            //             // ll.print();    
                                        
                            // ll.deleteNthfromEnd(3);
                            // ll.print();    
    
                            // ll.addLast(1);
                            // ll.addLast(2);
                            // ll.addLast(2);
                            // ll.addLast(1);
                            // ll.print();
                            // System.out.println(ll.checkPalindrome());


                            // head =new Node(1);
                            // Node temp=new Node(2);
                            // head.next=temp;
                            // head.next.next=new Node (03);
                            // head.next.next.next=temp;
                            // System.out.println(isCycle());
                            // removeCycle();
                            // System.out.println(isCycle());

  LinkedList ll=new LinkedList();
  ll.addLast(1);
  ll.addLast(2);
  ll.addLast(3);
  ll.addLast(4);
  ll.addLast(5);
  ll.addLast(6);
   ll.print();

   ll.zigZag();
   ll.print();

}                        

}
