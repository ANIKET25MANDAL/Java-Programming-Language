import java.util.*;

import javax.print.DocFlavor.READER;
public class Strings {
    public static void printLetters(String str ){
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();

    }
    public static boolean Palindrome(String str){
        int n=str.length();
        for(int i=0;i<n/2;i++){
            if(str.charAt(i) != str.charAt(n-1-i)){
                return false;
            }

        }
        return true;
    }
    public static float get_Shortest_Path(String path){
        int x=0, y=0;
        for(int i=0;i<path.length();i++){
            char Direction=path.charAt(i);
           //East
           if(Direction=='E'){
            x++;
           }
           //West
           else if(Direction=='w'){
            x--;
           }
           //North
           else if(Direction=='N'){
            y++;
           }
           //South
           else {
            y--;
           }

        }
        int X_square=x*x;
        int Y_square=y*y;
        return (float)Math.sqrt(X_square  +  Y_square);
    }
    public static String subString(String str,int si,int ei){
        String substr="";
        for(int i=si;i<ei;i++){
            substr+=str.charAt(i);
        }
        return substr;
    }
    //SUBSTRING FUNCTON IN A STRING
            // public static void main(String[] args) {
                
            //     String str="Hello World";
            //     //   System.out.println(subString(str, 0, 5));
            //     //   Java have its own substring function
            //     System.out.println(str.substring(0,5));

            // }


    //LARGEST STRING
            // public static void main(String[] args) {
            //     String fruits[]={"apple","mango","banana"};
            //     String  largest=fruits[0];
            //     for(int i=1;i<fruits.length;i++){
            //         if(largest.compareTo(fruits[i])<0){
            //             largest=fruits[i];
            //         }
                    
            //     }
            //     System.out.println(largest);
                
            // }
    //Append functon in a StringBuilder
        // public static void main(String[] args) {
        //     StringBuilder sb=new StringBuilder("");
        //     for(char ch='a';ch<='z';ch++){
        //         sb=sb.append(ch);
        //     }
        //     System.out.println(sb);
        // }    
        
        //Convert letters to uppercase
    public static String toUpperCase(String str){
        StringBuilder sb=new StringBuilder("");
        char ch=Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==' '&&i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));  

            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();


    }
        // public static void main(String[] args) {
        //     String str="hi, i am aniket";
        //     System.out.println(toUpperCase(str));

        // }
public static String compress(String str){
 String newStr="";
 for(int i=0;i<str.length();i++){
    Integer count=1;
    while (i<str.length()-1&& str.charAt(i)==str.charAt(i+1)) {
        count++;
        i++;
    }                                                                  //Time Complexity =O(n)
    newStr+=str.charAt(i);                                               //because loop is runnning to its length
    if (count>1) {
        newStr+=count.toString();
    }
 }
 return newStr;
}
// public static void main(String[] args) {
//     String str="aaabbcccdd";
//     System.out.println(compress(str));

// }
// }
public static void ODD_or_EVen(int n){
    int bitmask=1;
    if((n&bitmask)==0){
        System.out.println("even number");
    }
    else{
        System.out.println("odd number");
    }
}
            // public static void main(String[] args) {
            // System.out.println(5&6);    //Bitwise AND     (&)
            // System.out.println(5|6);    //Bitwise OR      (|)
            // System.out.println(5^6);    //Bitwise XOR     (^)
            // System.out.println(~5);     //Bitwise NOT     (~)
            // System.out.println(5<<2);  //Bitwise Left Shift(<<)    formula ->   a*2^b
            // System.out.println(6>>1);  //Bitwise Right Shift(>>)   formula ->   a/2^b     
            // }

public static int Get_ith_Bit(int n,int i){
    int bitmask=1<<i;
    if((n&bitmask)==0){
        return 0;
    }
   return 1; 
}  
public static int Set_ith_Bit(int n,int i){
    int bitmask=1<<i;
    return n|bitmask;
}   
public static int Clear_ith_Bit(int n,int i){
    int bitmask= ~(1<<i);
  return n&bitmask;
} 
public static int update_ith_Bit(int n,int i,int newBit) {
                // if(newBit==0){
                //     return Clear_ith_Bit(n, i);
                // }
                // else 
                // return Set_ith_Bit(n, i);

    n=Clear_ith_Bit(n, i);
    int bitmask=newBit<<i;
    return n|bitmask;

}  
public static int clearBits_in_Range(int n,int i,int j){
    int a=((~0)<<(j+1));
    int b=(1<<i)-1;
    int bitmask=a|b;
    return n&bitmask;
}   
                // public static void main(String[] args) {
                //     System.out.println(clearBits_in_Range(10, 2, 4));
                // }
public static boolean isPower_of_Two(int n){
    return (n&(n-1))==0;
   
}
                // public static void main(String[] args) {
                //     System.out.println(isPower_of_Two(128));
                // }

public static int Count_Set_Bits(int n){
    int count=0;
    while (n>0) {
        if((n&1)!=0){
            count++;
        }
        n=n>>1;  
    }
    return count;
}
                // public static void main(String[] args) {
                //     System.out.println(Count_Set_Bits(15));
                // }

public static int fast_Expo(int a,int n){
    int ans=1;
    while (n>0) {
        if((n&1)!=0){
            ans=ans*a;

        }
        a=a*a;
        n=n>>1;
    }
    return ans;
}
            // public static void main(String[] args) {
            //     System.out.println(fast_Expo(5, 3));
            // }

}    