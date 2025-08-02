import java.util.*;
    public class BasicSorting {

    public static void bubbleSort(int arr[]){
    for(int turn=0;turn<arr.length;turn++){
    for(int j=0;j<arr.length-1-turn;j++){
        if(arr[j]>arr[j+1]){
            int temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
        }
        }

        }

        }

        public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
        }
        System.out.println();
        }

        public  static void selectonSort(int arr[]){
            for(int i=0;i<arr.length-1;i++){
                int minPosition=i;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[minPosition]>arr[j]){
                        minPosition=j;

                    }
                }
                int temp=arr[minPosition];
                arr[minPosition]=arr[i];
                arr[i]=temp;
            }
        }
        public static void insertionSort(int arr[]){
            for(int i=1;i<arr.length;i++){
                int current_element=arr[i];
                int previous_element=i-1;
                //finding out the correct position to insert
                while (previous_element>=0&&arr[previous_element]>current_element) {
                    arr[previous_element+1]=arr[previous_element];
                    previous_element--;
                    
                }
                //insertion of our element
                arr[previous_element+1]=current_element;


            }
        }
        public static void counting_Sort(int arr[]){
            int largest=Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
                largest=Math.max(largest, arr[i]);
            }
            int count[]=new int[largest+1];
            for(int i=0;i<arr.length;i++){
                count[arr[i]]++;
            }
            //Sorting
            int j=0;
            for(int i=0;i<arr.length;i++){
                while (count[i]>0) {

                    arr[j]=i;
                    j++;
                    count[i]--;
                    
                }

            }
        }

        public static void main(String args[]){
            int  arr[]={1,4,1,3,2,4,3,7};
           counting_Sort(arr);
            printArr(arr);
        }
}
