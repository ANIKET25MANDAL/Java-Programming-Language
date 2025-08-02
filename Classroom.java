import java.util.LinkedList;
import java.util.*;
//Linked List in java collection framework
                                   // public class Classroom {


                                   // public static void main(String[] args) {
                                   //      //Linked List in java collection framework


                                   //           //create
                                   //                LinkedList<Integer>ll=new LinkedList<>();

                                   //           //add
                                   //                ll.addLast(1);
                                   //                ll.addLast(2);
                                   //                ll.addFirst(0);
                                   //                System.out.println(ll);
                                   //           //remove
                                   //                ll.removeLast();
                                   //                ll.removeFirst();
                                   //                System.out.println(ll);
                                   // }   
                                   // }

                                   
//Stack using java Collection framework
                                   // public class Classroom {
                                    //Stack using java Collection framework
                                   // public static void main(String[] args) {
                                   //      //Stack s=new Stack();   instead of this line you can write the line in below given
                                   //      Stack<Integer>s=new Stack<>();
                                   //      s.push(1);
                                   //      s.push(2);
                                   //      s.push(3);

                                   //      while (!s.isEmpty()) {
                                   //           System.out.println(s.peek());
                                   //           s.pop();
                                   //      }

                                   //      }   
                                   //}   
                                   
                                   
//push at the Bottom of the stack
   public class Classroom {

     public static void pushAtBottom(Stack<Integer>s,int data){
          if (s.isEmpty()) {
               s.push(data);
               return;
          }
          int top=s.pop();
          pushAtBottom(s, data);
          s.push(top);
     }
                              // public static void main(String[] args) {
                              //      Stack<Integer>s=new Stack<>();
                              //      s.push(1);
                              //      s.push(2);
                              //      s.push(3);

                              //      pushAtBottom(s,4);
                              //      while (!s.isEmpty()) {
                              //           System.out.println(s.pop());
                              //      }

                              //      }



//Reverse a String using a stack
    public static String reverseString(String str){
           Stack<Character>s=new Stack<>();
           int idx=0;
           while (idx<str.length()) {
               s.push(str.charAt(idx));
               idx++;
           }

          StringBuilder result=new StringBuilder("");
          while (!s.isEmpty()) {
               char curr=s.pop();
               result.append(curr);
          } 
          return result.toString();
    }     
                                   //     public static void main(String[] args) {
                                   //          String str="abc";
                                   //          String result=reverseString(str);
                                   //          System.out.println(result);
                                   //     }

       

    //Reverse a Stack
      public static void reverseStack(Stack<Integer>s){
          if (s.isEmpty()) {
               return;
          }
          int top=s.pop();
          reverseStack(s);
          pushAtBottom(s, top);


      }

      public static void printStack(Stack<Integer>s){
          while (!s.isEmpty()) {
               System.out.println(s.pop());
          }
      }


                                        //   public static void main(String[] args) {
                                        //      Stack<Integer>s=new Stack<>();
                                        //      s.push(1);
                                        //      s.push(2);
                                        //      s.push(3);
                                        //      reverseStack(s);
                                        //      printStack(s);
                                        //   }


    //Stock Span Problem
    
     public static void stockSpan(int sotcks[],int span[]){
             Stack<Integer>s=new Stack<>();
             span[0]=1;
             s.push(0);
             for(int i=1;i<sotcks.length;i++){
               int currPrice=sotcks[i];
               while (!s.isEmpty() && currPrice>sotcks[s.peek()]) {
                    s.pop();
               }
                if (s.isEmpty()) {
                    span[i]=i+1;
                }
                else{
                    int prevHigh=s.peek();
                    span[i]=i-prevHigh;
                }
                s.push(i);
             }
     }
                                             //   public static void main(String[] args) {
                                             //      int sotcks[]={100,80,60,70,60,85,100};
                                             //      int span[]=new int[sotcks.length];
                                             //        stockSpan(sotcks,span);

                                             //        for(int i=0;i<span.length;i++){
                                             //           System.out.print(span[i]+" ");
                                             //        }
                                             //   }
    


    //Next Greater element in the Right
       /*  
          public static void main(String[] args) {
               int arr[]={6,8,0,1,3};
               Stack<Integer>s=new Stack<>();
               int nextGreater[]=new int[arr.length];

               for(int i=arr.length-1;i>=0;i--){
                       //step 1: while loop chalana
                         while (!s.isEmpty() && arr[s.peek()]<=arr[i]) {
                              s.pop();
                         }

                       //step 2: if-else check karna
                         if (s.isEmpty()) {                        //Time complexity=O(n) for Next Greater element
                              nextGreater[i]=-1;
                         }
                         else{
                              nextGreater[i]=arr[s.peek()];
                         }

                       //step 3: element ko push karna
                         s.push(i);

               }

               for(int i=0;i<nextGreater.length;i++){
                    System.out.print(nextGreater[i]+" ");
               }
               System.out.println();
          }

     */

    
     
    // Valid Parentheses
    public static boolean isValid(String str){
     Stack<Character>s=new Stack<>();
       for(int i=0;i<str.length();i++){
          char ch=str.charAt(i);
          //opening  case
            if (ch=='('|| ch=='{'|| ch=='[') {
                s.push(ch);
            }
            //closing case
            else{
                if (s.isEmpty()) {
                    return false;
                }
                if (s.peek()=='(' && ch==')'
                || s.peek()=='{' && ch=='}'
                || s.peek()=='[' && ch==']') {
                    s.pop();
                }
                else{
                    return false;
                }
            }
       }
       if (s.isEmpty()) {
          return true;
       }
       else{
          return false;
       }
    }
                              //  public static void main(String[] args) {
                              //        String str="()({})[]";   //True ana chaliye
                              //        System.out.println(isValid(str));
                              //  } 

     


     //Duplicate Parentheses
          public static boolean isDuplicate(String str){
                 Stack<Character>s=new Stack<>();
                 for(int i=0;i<str.length();i++){
                    char ch=str.charAt(i);
                   
                      
                    //closing condition 
                         if (ch==')') {
                              int count=0;
                              while (s.peek()!='(') {
                                   s.pop();
                                   count++;
                              }
                              if (count<1) {
                                   return true;   //duplicate exists
                              }else{
                                   s.pop();    //we have poped our opening pair (
                              }
                         }else{
                                 //opening condition 
                                    s.push(ch);
                                    
                         }

                 }
             return false;    
          }
                                                       // public static void main(String[] args) {
                                                       //      String str="((a+b))";   //true 
                                                       //      String str2="(a-b)";    //false
                                                       //      System.out.println(isDuplicate(str2));

                                                       // }



     //Maximum Rectangle Area in a Histogram
           public static void maxArea_in_Histogram(int arr[]){
            int maxArea=0;
            int nsr[]=new int[arr.length];
            int nsl[]=new int[arr.length];
             
                  //Next smaller Right
                         Stack<Integer>s=new Stack<>();
                         for(int i=arr.length-1;i>=0;i--){
                              //step 1: while loop chalana
                                while (!s.isEmpty() && arr[s.peek()]>=arr[i]) {
                                     s.pop();
                                }
       
                              //step 2: if-else check karna
                                if (s.isEmpty()) {                      
                                     nsr[i]=arr.length;
                                }
                                else{
                                    nsr[i]=s.peek();
                                }
       
                              //step 3: element ko push karna
                                s.push(i);
       
                      }

                  //Next smaller Left
                          s=new Stack<>();
                         for(int i=0;i<arr.length;i++){
                                   //step 1: while loop chalana
                                   while (!s.isEmpty() && arr[s.peek()]>=arr[i]) {
                                        s.pop();
                                   }

                                   //step 2: if-else check karna
                                   if (s.isEmpty()) {                      
                                        nsl[i]=-1;
                                   }
                                   else{
                                        nsl[i]=s.peek();
                                   }

                                   //step 3: element ko push karna
                                   s.push(i);

                         }


                  //Current Area : Width=j-i-1;  or nsr[i]-nsl[i]-1;
                  for(int i=0;i<arr.length;i++){
                    int height=arr[i];
                    int width=nsr[i]-nsl[i]-1;
                    int currArea=height*width;
                    maxArea=Math.max(maxArea, currArea);

                  }

            System.out.println("Maximum Area in histogram = "+maxArea);

           }
         public static void main(String[] args) {
           int arr[]={2,1,5,6,2,3};   //heights in  histogram
           maxArea_in_Histogram(arr);
             

         }
   }                                   
     

