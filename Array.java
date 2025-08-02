import java.util.*;
public class Array {
  public static int Linear_Search(String item[],String key){
    for(int i=0;i<item.length;i++){
        if(item[i]==key){
            return i;
        }
        
    }
    return -1;
  }
  public static int getLargest(int numbers[]){
    int largest=Integer.MIN_VALUE;
    int smallest=Integer.MAX_VALUE;
    for(int i=0;i<numbers.length;i++){
        if(largest<numbers[i]){
            largest=numbers[i];

        }
        if(smallest>numbers[i]){
            smallest=numbers[i];
        }
    }
    System.out.println("Smallest value is:"+smallest);
    return largest;
  }

  public static int Binary_Search(int numbers[],int key){
    int start=0;
    int end=numbers.length-1;
    while (start<=end) {
        int mid=(start+end)/2;
        if(numbers[mid]==key){   //found on mid
            return mid;
        }
        if(numbers[mid]<key){
            start=mid+1;         //found on right
        }
        else               //found on left
         end=mid-1;
        
    }
    return -1;

  }
  public static void Reverse_Array(int numbers[]){
    int first=0;
    int last=numbers.length-1;
    while (first<last) {
        int temp=numbers[first];
        numbers[first]=numbers[last];
        numbers[last]=temp;
        first++;
        last--;


        
    }
    }
    public static void printPairs(int numbers[]){
      int total_no_of_pairs=0;
      for(int i=0;i<numbers.length;i++){
        int current_number=numbers[i];
        for(int j=i+1;j<numbers.length;j++){
          System.out.print("("+current_number+","+numbers[j]+")"+","+" ");
          total_no_of_pairs++;
        }
      System.out.println();
      }
      System.out.println("Total no of pairs="+total_no_of_pairs);
      
    }
    public static void subArray(int numbers[]){
      int total_subArray=0;
      for(int i=0;i<numbers.length;i++){
        int start=i;
        
        for(int j=i;j<numbers.length;j++){
          int end=j;
          for(int k=start;k<=end;k++){
            System.out.print(numbers[k]+" ");
          }
          total_subArray++;
          System.out.println();
        }
       System.out.println();
      }
      System.out.println("Total no of subArray="+total_subArray);

    }
    public static void Max_Sub_Array_Sum(int numbers[]){
      int current_sum=0;
      int maximum_sum=Integer.MIN_VALUE;
      for(int i=0;i<numbers.length;i++){
        int start=i;
        for(int j=i;j<numbers.length;j++){
          int end=j;
          current_sum=0;
          for(int k=start;k<=end;k++){
            current_sum+=numbers[k];
          }
          System.out.print(current_sum);
          if(maximum_sum<current_sum){
            maximum_sum=current_sum;
          }
          System.out.println();
        }
       System.out.println();
      }
      System.out.println("Maximum sum="+maximum_sum);
      
    }
    public static void Kadanes_Alogrithm(int numbers[]){
      int current_sum=0;
      int maximum_sum=Integer.MIN_VALUE;
      for(int i=0;i<numbers.length;i++){
        current_sum=current_sum+numbers[i];
        if(current_sum<0){
          current_sum=0;
        }
        maximum_sum=Math.max(current_sum,maximum_sum);
      }
      
      
      System.out.println("Maximum sum="+maximum_sum);
    }
    public static int trapped_Rain_Water(int height[]){
      int n=height.length;
      //Calculate left max boundary
      int leftMax[]=new int[height.length];
      leftMax[0]=height[0];
      for(int i=1;i<n;i++){
        leftMax[i]=Math.max(height[i], leftMax[i-1]);
      }
      //Calculate right max boundary
      int rightMax[]=new int[n];
      rightMax[n-1]=height[n-1]; 
      for(int i=n-2;i>=0;i--){
        rightMax[i]=Math.max(height[i], rightMax[i+1]);
      }

      int trappedWater=0;
      for(int i=0;i<n;i++){

         //Waterlevel=min(left ,right)
        int Waterlevel=Math.min(leftMax[i], rightMax[i]);

        //trapped water=water level-building height 
        trappedWater+=Waterlevel-height[i];
      }
      return trappedWater;
      
      
    }
    public static int Buy_And_Sellstock(int prices[]){
      int buyPrice=Integer.MAX_VALUE;
      int maxProfit=0;
      for(int i=0;i<prices.length;i++){
        if(buyPrice<prices[i]){
          int profit=prices[i]-buyPrice;
          maxProfit=Math.max(maxProfit, profit);
        }
        else
        buyPrice=prices[i];

      }
      return maxProfit;

    }
    public static boolean dublicate_Array(int numbers[]){
      for(int i=0;i<numbers.length;i++){
        for(int j=i+1;j<numbers.length;j++){
          if(numbers[i] == numbers[j]){
            return true;
          }
        
        }
      }
      return false;

    }
    
  
    public static void main(String[]args){
      int nums[]={1,2,3,4,5,6,1};
      System.out.println(dublicate_Array(nums));
    
        
    }
}
