import java.util.*;
import java.util.LinkedList;
public class QueueB {
    /*
    static class Queue {
           static int arr[];
           static int size;
           static int rear;

           Queue(int n){
            arr=new int[n];
            size=n;
            rear=-1;
           }

           public static boolean isEmpty(){
              return rear==-1;
           }

           //Add function
            public static void add(int data){
                if (rear==size-1) {
                    System.out.println("Queue is full");
                    return;
                }
                rear=rear+1;
                arr[rear]=data;

            }

           //Remvoe Function
            public static int remove(){
                if (isEmpty()) {
                    System.out.println("Queue is empty");
                    return -1;
                }
                int front=arr[0];
                 for(int i=0;i<rear;i++){
                    arr[i]=arr[i+1];
                 }
                 rear=rear-1;
                return front;
            } 

           //Peek Function
            public static int peek(){
                if (isEmpty()) {
                    System.out.println("Queue is empty");
                    return -1;
                }
               return arr[0]; 
            } 
        
    }


    public static void main(String[] args) {
        Queue q=new Queue(5);
         q.add(1);
         q.add(2);
         q.add(3);
        
         while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
         }
    } 
    */


//Circular Queue using Arrays
    
          /*   static class Queue {
            static int arr[];
            static int size;
            static int rear;
            static int front;

            Queue(int n){
                arr=new int[n];
                size=n;
                rear=-1;
                front=-1;
            }

            public static boolean isEmpty(){
                return rear== -1 && front== -1;
            }

            public static boolean isFull(){
                return (rear+1)%size==front;
            }

            //Add function
                public static void add(int data){
                    if (isFull()) {
                        System.out.println("Queue is full");
                        return;
                    }
                    //Adding 1st elemenet first time
                    if (front==-1) {
                        front=0;
                    }
                    rear=(rear+1)%size;
                    arr[rear]=data;

                }

            //Remvoe Function
                public static int remove(){
                    if (isEmpty()) {
                        System.out.println("Queue is empty");
                        return -1;
                    }
                    int result=arr[front];
                    //Last elemnt ko jab ham delete kar rahe hai
                     if (front==rear) {
                        rear=front= -1;
                     }else{
                        front=(front+1)%size;
                     }
                    return result;
                } 

            //Peek Function
                public static int peek(){
                    if (isEmpty()) {
                        System.out.println("Queue is empty");
                        return -1;
                    }
                return arr[front]; 
                } 

            }


            public static void main(String[] args) {
            Queue q=new Queue(3);
            q.add(1);
            q.add(2);
            q.add(3);
            System.out.println(q.remove());
            q.add(4);
            System.out.println(q.remove());
            q.add(5);


            while (!q.isEmpty()) {
                System.out.println(q.peek());
                q.remove();
            }
            }
 */           
            

//Queue using Linked List
   
/* 
   public static class Node {
         int data;
         Node  next;

         Node(int data){
            this.data=data;
            this.next=null;
         }
   }   
    
          static class  Queue{
                static Node head=null;
                static Node tail=null;

                public static boolean isEmpty(){
                    return head==null && tail==null;
                 }
                //Add Function
                public static void add(int data){
                    Node newNode=new Node(data);
                    if (head==null) {
                        head=tail=newNode;
                        return;
                    }
                    tail.next=newNode;
                    tail=newNode;

                } 
                //Remvoe Function
                public static int remove(){
                    if (isEmpty()) {
                        System.out.println("Queue is empty");
                        return -1;
                    }
                    int front=head.data;
                    //when single element is present
                    if (head==tail) {
                        tail=head=null;
                    }
                    else{
                        head=head.next;
                    }
                    return front;
                }

                 //Peek Function
                 public static int peek(){
                    if (isEmpty()) {
                        System.out.println("Queue is empty");
                        return -1;
                    }
                return head.data; 
                }     
                  

            }


            public static void main(String[] args) {
                Queue q=new Queue();
                q.add(1);
                q.add(2);
                q.add(3);
    
                while (!q.isEmpty()) {
                    System.out.println(q.peek());
                    q.remove();
                }
                }

*/

//Queue using java Collecton Framework
         
   /* 
                public static void main(String[] args) {
                //Queue q=new Queue();       instead of this we will write  which is present in next line
                Queue<Integer>q=new LinkedList<>();   //LinkedList ke jagh per ArrayDeque bhi likh sakte hai
                q.add(1);
                q.add(2);
                q.add(3);

                while (!q.isEmpty()) {
                    System.out.println(q.peek());
                    q.remove();
                }
                }
 
*/

//Queue using 2 Stacks
     /* 
     public static class Queue {
            static Stack<Integer>s1=new Stack<>();
            static Stack<Integer>s2=new Stack<>();

            public static boolean isEmpty(){
                return s1.isEmpty();
            }
            //Add function    this take O(n) time else remove and peek take linear time i.e O(1)
            public static void add(int data){
                //Step 1
                while (!s1.isEmpty()) {
                    s2.push(s1.pop());
                }
                //step 2
                s1.push(data);
                //step 3
                while (!s2.isEmpty()) {
                    s1.push(s2.pop());
                }

            }
            //Remove function
            public static int remove(){
                if (isEmpty()) {
                    System.out.println("Queue is empty");
                    return -1;
                }
               return s1.pop(); 
            }
            //Peek functon
            public static int peek(){
                if (isEmpty()) {
                    System.out.println("Queue is empty");
                    return -1;
                }
               return s1.peek(); 
            }
        
     }

     public static void main(String[] args) {
            Queue q=new Queue();
            q.add(1);
            q.add(2);
            q.add(3);

            while (!q.isEmpty()) {
                System.out.println(q.peek());
                q.remove();
            }
     }
*/


//Stack using 2 Queues
   /* 
       public static class Stack {
             static Queue<Integer>q1=new LinkedList<>();
             static Queue<Integer>q2=new LinkedList<>();

             public static boolean isEmpty(){
                return q1.isEmpty()&&q2.isEmpty();
             }
               //Add function
             public static void push(int data){
                if (!q1.isEmpty()) {
                    q1.add(data);
                }else{
                    q2.add(data);
                }
             }

             //Remove function
             public static int pop(){
                if (isEmpty()) {
                    System.out.println("Empty Stack");
                    return -1;
                }
                int top= -1;
                  //case 1:
                  if (!q1.isEmpty()) {
                    while (!q1.isEmpty()) {
                        top=q1.remove();
                        if (q1.isEmpty()) {
                            break;
                        }
                        q2.add(top);
                    }
                  }else{     //case 2:
                    while (!q2.isEmpty()) {
                        top=q2.remove();
                        if (q2.isEmpty()) {
                            break;
                        }
                        q1.add(top);
                    }
                  }
                return top;  
             }
             //peek function
             public static int peek(){
                if (isEmpty()) {
                    System.out.println("Empty Stack");
                    return -1;
                }
                int top= -1;
                  //case 1:
                  if (!q1.isEmpty()) {
                    while (!q1.isEmpty()) {
                        top=q1.remove();
                        q2.add(top);
                    }
                  }else{     //case 2:
                    while (!q2.isEmpty()) {
                        top=q2.remove();
                        q1.add(top);
                    }
                  }
                return top;  
             }
             
       }

       public static void main(String[] args) {
         Stack s=new Stack();
          s.push(1);
          s.push(2);
          s.push(3);
          while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
          }
       }
*/

//First Non-Repeating Letter
     /* 
       public static void printNonRepeating(String str){
          int freq[]=new int[26];  //'a'-'z' we can track
          Queue<Character>q=new LinkedList<>();
          for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;

            while (!q.isEmpty() && freq[q.peek()-'a']>1) {
                q.remove();
            }
            //case 1 
             if (q.isEmpty()) {
                System.out.println(-1+"");
             }
             else{
                System.out.println(q.peek()+" ");
             }
          }
         
       }


    


  public static void main(String[] args) {
    String str="aabccxb";
    printNonRepeating(str);
 
 
  }
 */

//Interleave 2 Halves of a Queue(even length)
     /* 
     public static void Interleave(Queue<Integer>q){
         Queue<Integer>firstHalf= new LinkedList<>();
         int size=q.size();
          for(int i=0;i<size/2;i++){
              firstHalf.add(q.remove());
          }

          while (!firstHalf.isEmpty()) {
             q.add(firstHalf.remove());
             q.add(q.remove());
          }
     }

      public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        Interleave(q);
        //for printing
         while (!q.isEmpty()) {
            System.out.print(q.remove()+" ");
         }
         System.out.println();

      }

      */

//Queue Reversal
   /* 
    public static void QueueReversal(Queue<Integer>q){
         Stack<Integer>s=new Stack<>();

           while (!q.isEmpty()) {
              s.push(q.remove());
           }

           while (!s.isEmpty()) {
              q.add(s.pop());
           }
    }

     public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        QueueReversal(q);
        //printing queue
          while (!q.isEmpty()) {
              System.out.print(q.remove()+" ");
          }

     }


     */




//Deque(New Data Structure)
     /* 
   public static void main(String[] args) {
      Deque<Integer> deque= new LinkedList<>();
      deque.addFirst(1);
      deque.addFirst(2);
      deque.addLast(3);
      deque.addLast(4);


         System.out.println(deque);
      deque.removeFirst();
      deque.removeLast();
        System.out.println(deque);     
        System.out.println("First element= "+deque.getFirst() );
        System.out.println("Last elemnet = "+deque.getLast());
   }
     
   */

//Implement Stack using Deque
  /* 
  static class Stack {
     Deque<Integer> deque=new LinkedList<>();
     //Add
      public  void push(int data){
        deque.addLast(data);

      }
      //Remove
       public int pop(){
        return deque.removeLast();
       }
       //Peek
        public int peek(){
            return deque.getLast();
        }

    
  } 
   public static void main(String[] args) {
      Stack s=new Stack();
      s.push(1);
      s.push(2);
      s.push(3);
      System.out.println("Peek="+s.peek());
      System.out.println(s.pop());
      System.out.println(s.pop());
      System.out.println(s.pop());
   }  
*/

//Implement Queue using Deque
static class Queue {
    Deque<Integer> deque=new LinkedList<>();
    //Add
     public  void add(int data){
       deque.addLast(data);

     }
     //Remove
      public int remove(){
       return deque.removeFirst();
      }
      //Peek
       public int peek(){
           return deque.getFirst();
       }
 } 

  public static void main(String[] args) {
    Queue q=new Queue();
    q.add(1);
    q.add(2);
    q.add(3);
    System.out.println("peek= "+q.peek());
    System.out.println(q.remove());
    System.out.println(q.remove());
    System.out.println(q.remove());
  }


   
        
}
