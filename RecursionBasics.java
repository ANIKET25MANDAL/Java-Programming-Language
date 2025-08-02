public class RecursionBasics {
    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        printDec(n-1);
    }

    public static void printInc(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        printInc(n-1);
        System.out.print(n+" ");
    }

    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        int Fn_1=factorial(n-1);
        int Fn=n*factorial(n-1);
        return Fn;
    }

    public static int Cal_Sum_of_Natural(int n){
        if(n==1){
            return 1;
        }
        int Sn=n+Cal_Sum_of_Natural(n-1);
        return Sn;
    }

    public static int fibonacci(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int FibN=fibonacci(n-1)+fibonacci(n-2);
        return FibN;
    }

    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    public static int firstOccurence(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }

        if(arr[i]==key){
            return i;
        }
       return firstOccurence(arr, key, i+1);
    }

    public static int lastOccurence(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        int isfound=lastOccurence(arr, key, i+1);
        if(isfound== -1 &&arr[i]==key ){
            return i;
        }
        return isfound;
    }

    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        return x*power(x, n-1);
    }
    
    public static int optimizedPower(int a,int n){
        if(n==0){
            return 1;
        }
        int halfPower=optimizedPower(a, n/2);
        int halfPowerSqr=halfPower*halfPower;
        //If n is odd
        if(n%2!=0){
            halfPowerSqr=a*halfPowerSqr; 
        }
        return halfPowerSqr;
    }

    public static int tillingProblem(int n){    //2*n  floor size
           //Base case
           if(n==0||n==1){
            return 1;
           }
        //Verticle choice
        int VerticleTile=tillingProblem(n-1);

        //Horizontal choic
        int HorizontalTile=tillingProblem(n-2);

        int Total_Ways=VerticleTile+HorizontalTile;
        return Total_Ways;
    }

    public static void removeDuplicates(String str,int idx,StringBuilder newStr,boolean map[]){
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        char cuurChar=str.charAt(idx);
        if(map[cuurChar-'a']==true){
            //Duplicate
            removeDuplicates(str, idx+1, newStr, map);
        }
        else{
            map[cuurChar-'a']=true;
            removeDuplicates(str, idx+1, newStr.append(cuurChar), map);
        }
    }

    public static int frinedsPairing(int n){
        if(n==1||n==2){
            return n;
        } 
        return frinedsPairing(n-1)+(n-1)*frinedsPairing(n-2);
    }

    public static void printBinStrings(int n,int lastPosition,String str){
        if(n==0){
            System.out.println(str);
            return;
        }
        printBinStrings(n-1, 0, str+"0");
        if(lastPosition==0){
            printBinStrings(n-1, 1, str+"1");
        }
    }


    public static void main(String[] args) {
       printBinStrings(2, 0, "");
        
    }
}
