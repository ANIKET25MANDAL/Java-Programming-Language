public class DividenConquer {
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void mergeSort(int arr[],int si,int ei){
        if(si>=ei){
            return ;
        }
        //kaam
        int mid=si+(ei-si)/2;                     //(si+ei)/2
        mergeSort(arr, si, mid);                 //left part
        mergeSort(arr, mid+1, ei);              //right part
        merge(arr,si,mid,ei);           //New array for merging
    }

    public static  void  merge(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;                            //This is my itterator for left part
        int j=mid+1;                         //This is my itterator for right part
        int k=0;                            // This is my itterator for temporary array
        while (i<=mid && j<=ei) {
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
                k++;
            }
            else{
                temp[k]=arr[j];
                j++;
                k++;
            }    
        }
        while (i<=mid) {
            temp[k++]=arr[i++]; 
            
        }
        while (j<=ei) {
            temp[k++]=arr[j++];
        }

        //copy temp array to original array
        for(k=0,i=si;  k<temp.length;  k++,i++){
            arr[i]=temp[k];

        }

    }

    public static void quickSort(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int pidx=partiotion(arr,si,ei);
        quickSort(arr, si, pidx-1);     //left part less than pivot
        quickSort(arr, pidx+1, ei);      //Right part less than pivot

    }
    public static int  partiotion(int arr[],int si,int ei){
        int pivot=arr[ei];
        int i=si-1;
        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //Swap
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }

        }
        i++;
        int temp=pivot;
                arr[ei]=arr[i];
                arr[i]=temp;
                return i;

    }
    
    public static int Rotated_Array_Search(int arr[],int target,int si,int ei){
        if(si>ei){
            return -1;
        }

        //Kaam
        int mid=si+(ei-si)/2;
         //case
         if(arr[mid]==target){
            return mid;
         }
         // mid on L1
         if(arr[si]<=arr[mid]){
            //Case a:
            if(arr[si]<=target && target<=arr[mid]){
              return Rotated_Array_Search(arr, target, si, mid-1);
            }
            else{
                //Case b:
               return Rotated_Array_Search(arr, target, mid+1, ei);
            }
         }


         //mid on L2
         else{
               //Case c:
               if(arr[mid]<=target && target <=arr[ei]){
                return Rotated_Array_Search(arr, target, mid+1, ei);
               }
               else{
                //Case d:
                    return Rotated_Array_Search(arr, target, si, mid-1);
               }
         }


    }
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
       int target_index= Rotated_Array_Search(arr, target, 0, arr.length-1);
       System.out.println(target_index);
        
    }
}
