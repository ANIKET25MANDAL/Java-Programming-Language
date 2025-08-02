import java.util.*;
public class GreedyAlgorithms {
   /* 
    //Activity Selection    O(n)
    public static void main(String[] args) {
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};   //Already end time has been sorted
        int maxAct=0;
        ArrayList<Integer> ans=new ArrayList<>();
        //1st activity
        maxAct=1;
        ans.add(0);
        int lastEnd=end[0];
        for(int i=1;i<end.length;i++){
           if (start[i]>=lastEnd) {
            //activity select
            maxAct++;
            ans.add(i);
            lastEnd=end[i];
           }
        }
        System.out.println("max activities= "+maxAct);
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");

        }
        System.out.println();
        


    }   
    */
    //Activity Selection but end time is not been sorted
        /* 
    public static void main(String[] args) {
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};   
        //if ending array is not sorted then make 2D Array
         int activities[][]=new int[start.length][3];   
         for(int i=0;i<start.length;i++){
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];
         }

         //lamda function  -> short form of big function
         Arrays.sort(activities,Comparator.comparingDouble(o ->o[2]));
         


        int maxAct=0;
        ArrayList<Integer> ans=new ArrayList<>();
        //1st activity
        maxAct=1;
        ans.add(activities[0][0]);
        int lastEnd=activities[0][2];
        for(int i=1;i<end.length;i++){
           if (activities[i][1]>=lastEnd) {
            //activity select
            maxAct++;
            ans.add(activities[i][0]);
            lastEnd=activities[i][2];
           }
        }
        System.out.println("max activities= "+maxAct);
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");

        }
        System.out.println();
        


    }   

    */



   //Fractional Knapsack
       /* 
    public static void main(String[] args) {
        int val[]={60,100,120};
        int weight[]={10,20,30};
        int W=50;
        double ratio[][]=new double[val.length][2];
        //0th col-> index; 1st col-> ratio
        for(int i=0;i<val.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=val[i]/(double)weight[i];
            
        }
          //ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
        
         int capacity=W;
         int final_value=0;
          for(int i=ratio.length-1;i>=0;i--){
            int idx=(int)ratio[i][0];
            if (capacity>=weight[idx]) {   //included full item
                final_value+=val[idx];
                capacity-=weight[idx];
            }
            else{
                //include fractional item
                final_value+= (ratio[i][1]*capacity);
                capacity=0;
                break;
            }
          }
       System.out.println("Final value= "+final_value);
       
    }

    */


  //Minimum Sum absolute difference
      /* 
       public static void main(String[] args) {
         int A[]={4,1,8,7};
         int B[]={2,3,6,5};
         Arrays.sort(A);
         Arrays.sort(B);
 
         int minDiff=0;
         for(int i=0;i<A.length;i++){             //T.C->   O(nlog n)
            minDiff+=Math.abs(A[i]-B[i]);
         }
         System.out.println("Minimum absolute differece of pairs="+ minDiff);

       }

       */ 


  //Maximum Length chain of Pairs
       /* 
       public static void main(String[] args) {        //T.C->   O(nlog n)
          int pairs[][]={{5,24}, {39,60}, {5,28}, {27,40}, {50,90} };
            Arrays.sort(pairs,Comparator.comparingDouble(o->o[1]));
            int chainLength=1;
            int chainEnd=pairs[0][1];   //Last selected pair end
             for(int i=1;i<pairs.length;i++){
                if (pairs[i][0]>chainEnd) {
                    chainLength++;
                    chainEnd=pairs[i][1];

                }
             }
             System.out.println("Maximum length of chain= "+chainLength);
       }
   
     */


 //Indian Coin
    /* 
      public static void main(String[] args) {
        Integer Coins[]={1,2,5,10,20,50,100,500,2000};
          Arrays.sort(Coins,Comparator.reverseOrder());
          int CountOfCoins=0;
          int amount=590;
          ArrayList<Integer>ans=new ArrayList<>();
          for(int i=0;i<Coins.length;i++){
            if (Coins[i]<= amount) {
                while (Coins[i]<=amount) {
                    CountOfCoins++;
                    ans.add(Coins[i]);
                    amount-=Coins[i];
                }
            }
          }
          System.out.println("Total minimum coins used= "+CountOfCoins);

          for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i) +" ");
          }
          System.out.println();
      }  
      
      */


  //Job Sequencing Problem

      static class Job {
        int deadline;
        int profit;
        int id;  //0(A), 1(B), 2(C), 3(D)
        
           
        public Job(int i, int d, int p){
          id=i;
          profit=p;
          deadline=d;
       }
        
      }
      
     public static void main(String[] args) {
      int jobsInfo[][]={{4,20},{1,10},{1,40},{1,30}};
          ArrayList<Job> jobs=new ArrayList<>();
          for(int i=0;i<jobsInfo.length; i++){
           jobs.add (new Job(i,jobsInfo[i][0],jobsInfo[i][1]));
          }
          Collections.sort(jobs,(obj1,obj2)-> obj2.profit-obj1.profit);   //sorting in decending order

       ArrayList<Integer> seq=new ArrayList<>();
       int time=0;
       for(int i=0;i<jobs.size();i++){
        Job curr=jobs.get(i);
        if (curr.deadline>time) {
          seq.add(curr.id);
          time++;
        }
       }

       //print sequence
         System.out.println("maximum jobs= "+seq.size());
         for(int i=0;i<seq.size();i++){
          System.out.print(seq.get(i)+" ");
         }

         System.out.println();
     }  

}
