import java.util.ArrayList;
import java.util.*;
import java.util.Collections;
public class ArrayLists {
    public static void swap(ArrayList<Integer>list,int index1,int index2){
        int temp=list.get(index1);
        list.set(index1,list.get(index2));
        list.set(index2,temp);

    }
//Brute force method
            // public static int storeWater(ArrayList<Integer>height){
            //     int maxWater=0;
            //     //brute force
            //     for(int i=0;i<height.size();i++){
            //         for(int j=i+1;j<height.size();j++){
            //             int ht=Math.min(height.get(i), height.get(j));
            //             int width=j-i;
            //             int currWater=ht*width;
            //             maxWater=Math.max(maxWater, currWater);
            //         }
            //     }
            //     return maxWater;

            // }
       
 //2 pointer approach           
     public static int storeWater(ArrayList<Integer>height){
            int maxWater=0;
            int lp=0;
            int rp=height.size()-1;
            while (lp<rp) {
                //Calculate water area
                int ht=Math.min(height.get(lp), height.get(rp));
                int width=rp-lp;
                int currWater=ht*width;
                maxWater=Math.max(maxWater, currWater);

                //update ptr
                if(height.get(lp)<height.get(rp)){
                    lp++;
                }
                else{
                    rp--;
                }
            }
            return maxWater;

     }  

//Brute force approcah on pairSum-1     
            //  public static boolean pairSum1(ArrayList<Integer>list,int target){
            //     for(int i=0;i<list.size();i++){
            //         for(int j=i+1;j<list.size();j++){
            //             if(list.get(i)+list.get(j)==target){
            //                 return true;
            //             }
            //         }
            //     }
            //     return false;
            //  }

 //2 pointer approach
 public static boolean pairSum1(ArrayList<Integer>list,int target){
    int lp=0;
    int rp=list.size()-1;

 while (lp!=rp) {               //OR   while(lp<rp)    
    //case1:
       if(list.get(lp)+list.get(rp)==target){
        return true;
       }
    //case 02:   
       else if(list.get(lp)+list.get(rp) < target){
        lp++;
       }
    //case 03:   
       else
       {
        rp--;
       }
 }
return false;
 }

  //2 pointer approach of pairSum2
  public static boolean pairSum2(ArrayList<Integer>list,int target){
   int bp=-1; int n=list.size();
   for(int i=0;i<list.size();i++){
    if(list.get(i)>list.get(i+1)){     //breaking point
         bp=i;
       break;
    } 
}
int lp=bp+1;  //smallest element
int rp=bp;  //largest element 
while (lp!=rp) {
    //case1:
    if(list.get(lp)+list.get(rp)==target){
        return true;
       }
    //case 02:   
       else if(list.get(lp)+list.get(rp) < target){
        lp=(lp+1)%n;
       }
    //case 03:   
       else
       {
        rp=(n+rp-1)%n;
       }
    
}
return false;
  }
        public static void main(String[] args) {
        //ClassName objectName =new ClassName();
        //Array list is a part of collection framework

                // ArrayList<Integer>list=new ArrayList<>();
                // ArrayList<String>list2=new ArrayList<>();
                // ArrayList<Boolean>list3=new ArrayList<>();


                // //Add element operation
                // list.add(1);                                   //Time complexity  O(1)
                // list.add(2);
                // list.add(3);
                // list.add(4);
                // list.add(5);
                //         /*  list.add(1,9);    //another way of adding element at particular index     //Time complexity O(n)
                //         System.out.println(list);
                //         //Get element operation 
                //         int element=list.get(2);                 //Time complexity=O(1)
                //         System.out.println(element);
                //         //Delete element operation
                //         list.remove(2);                        //Time complexity=O(n)
                //         System.out.println(list);
                //         // Set element at Index
                //         list.set(2, 10);                //Time complexity=O(n)
                //         System.out.println(list);
                //         //contains element
                //         System.out.println(list.contains(1));         //Time complexity=O(n)
                //         System.out.println(list.contains(11));
                //         */
                // //Size of ArrayList
                // System.out.println(list.size());
                // //print ArrayList
                // for(int i=0;i<list.size();i++){
                // System.out.print(list.get(i)+" ");
                // }
                // System.out.println();
                // //print Reverse of ArrayList
                // for(int i=list.size()-1;i>=0;i--){
                // System.out.print(list.get(i)+" ");
                // }

                                // //Maximum in an ArrayList
                                // list.add(2);                                   
                                // list.add(5);
                                // list.add(9);
                                // list.add(3);
                                // list.add(6);
                                // int max=Integer.MIN_VALUE;
                                // for(int i=0;i<list.size();i++){
                                //      if(max<list.get(i)){
                                //          max=list.get(i);       // max=Math.max(max, list.get(i));
                                //      }
                                    
                                // }
                                // System.out.println("Maximum element = "+max);
                // //Swap of 2 numbers
                // list.add(2);                                   
                // list.add(5);
                // list.add(9);
                // list.add(3);
                // list.add(6);          
                // int index1=1;
                // int index2=3;
                // System.out.println(list);
                // swap(list,index1,index2);          
                // System.out.println(list);  
                
                
                            // list.add(2);                                   
                            // list.add(5);
                            // list.add(9);
                            // list.add(3);
                            // list.add(6);    
                            //  System.out.println(list);
                            // Collections.sort(list);   //Sorting in ascending order
                            // System.out.println(list);

                            // Collections.sort(list,Collections.reverseOrder());    //Sorting in descending order(Comparator)
                            // System.out.println(list);

                        

  //Multi-dimensional ArrayLists
                // ArrayList<ArrayList<Integer>>mainList=new ArrayList<>();
                // ArrayList<Integer>list=new ArrayList<>();
                // list.add(1); list.add(2);
                // mainList.add(list);
                // ArrayList<Integer>list2=new ArrayList<>();
                // list2.add(3);   list2.add(4);
                // mainList.add(list2);
                // for(int i=0;i<mainList.size();i++){
                //     ArrayList<Integer>currList=mainList.get(i);
                //     for(int j=0;j<currList.size();j++){
                //         System.out.print(currList.get(j)+" ");
                //     }
                //     System.out.println();

                // }
                // //System.out.print(mainList);             you can print directly main list also

                                // ArrayList<ArrayList<Integer>>mainList=new ArrayList<>();   
                                //         ArrayList<Integer>list1=new ArrayList<>();
                                //         ArrayList<Integer>list2=new ArrayList<>();
                                //         ArrayList<Integer>list3=new ArrayList<>();
                                //         for(int i=1;i<=5;i++){
                                //         list1.add(i*1);     //1 2 3 4 5
                                //         list2.add(i*2);   //2 4  6 8 10
                                //         list3.add(i*3);    //3 6 9 12 15
                                        
                                //  }
                                //  mainList.add(list1);
                                //  mainList.add(list2);
                                //  mainList.add(list3);

                                //  for(int i=0;i<mainList.size();i++){
                                //     ArrayList<Integer>currList=mainList.get(i);
                                //     for(int j=0;j<currList.size();j++){
                                //         System.out.print(currList.get(j)+" ");
                                //     }
                                //     System.out.println();         
                                //  }
                                // // System.out.println(mainList);             you can directly print mainList also
  
                                
                //    ArrayList<Integer>height=new ArrayList<>();
                //    height.add(1);  
                //    height.add(8);  
                //    height.add(6);  
                //    height.add(2);  
                //    height.add(5);  
                //    height.add(4);  
                //    height.add(8);  
                //    height.add(3);  
                //    height.add(7);  
                //    System.out.println(storeWater(height));

                                //    ArrayList<Integer>list=new ArrayList<>();
                                //    list.add(1);
                                //    list.add(2);
                                //    list.add(3);
                                //    list.add(4);
                                //    list.add(5);
                                //    list.add(6);
                                //    int target=50;
                                //    System.out.println(pairSum1(list, target));


  //Sorted &Roated (pair sum-2) 02 pointer approach
  ArrayList<Integer>list=new ArrayList<>();
  list.add(11);
  list.add(15);
  list.add(6);
  list.add(8);
  list.add(9);
  list.add(10);
  int target=16;
  System.out.println(pairSum2(list, target));



}
}
