import java.util.*;
public class JavaBasics {
     public static boolean isPrime(int n){
         if(n==1)
         return false;
         boolean isPrime=true;
         for( int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
            isPrime=false;
            break;}
          }
         return isPrime;
          }
     public static void primesInRange(int n){
        for(int i=1;i<=n;i++){
           if(isPrime(i)){
            System.out.print(i+" ");
           }

           }
        }
        public static void binToDecimal(int binNumber){
            int n=binNumber;
            int power=0;
            int decimal=0;
            while (binNumber>0) {
                int lastDigit=binNumber%10;
                decimal=decimal+(int)(lastDigit*Math.pow(2, power));
                power++;
                binNumber=binNumber/10;
                
                
            }
            System.out.println("DECIMAL OF "+n +" is "+decimal);
        }
        
       public static void DecimalToBinary(int number){
        int binary=0;
        int power=0;
        while (number>0) {
            int remainder=number%2;
            binary=binary+(remainder*(int)Math.pow(10, power));
            power++;
            number=number/2;

            
        }
        System.out.println(binary);

       }
       public static  double Average(double a,double b,double c){
        return (a+b+c)/3;
       }
       public static boolean Even(int n){
        if(n%2==0){
            return true;
        }
        return false;
       }
       public static boolean checkPalintrom(int n){    
        int original=n;
        
        int result=0;
        while (n!=0) {
            int lastDigit=n%10;
            result=result*10+lastDigit;
            n=n/10;
            
            
        }
        return original==result;
           
       }
       public static int  Sum(int n){
              int original=n;
              int sum=0;
              while (n!=0) {
                int remainder=n%10;

                sum=sum+remainder;
                n=n/10;
              }
            return sum;
       }
       public static void hollowRectange(int totalRow,int TotalColumn){
        for(int row=1;row<=totalRow;row++){
            for(int column=1;column<=TotalColumn;column++){
                if(row==1||row==totalRow||column==1||column==TotalColumn){
                    System.out.print("* ");
                }
                else
                System.out.print("  ");            }
            System.err.println();
        }
       }
       public static void Inverted_And_Roated_Half_Pyramid(int n){
        
        for(int i=1;i<=n;i++){
            //For spaces
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            //For stars
            for(int k=1;k<=i;k++){
                System.out.print("* ");
        }
       
         System.out.println();
    }
}
public static void Inverted_And__Half_Pyramid_With_Numbers(int n){
    //no of lines
    for(int i=1;i<=n;i++){
        // Numbers
        for(int j=1;j<=n+1-i;j++){
            System.out.print(j);
        }
       
        System.out.println();
    }
}
public static void FloydsTriangle(int n){
    int count =1;
    for(int i=1;i<=n;i++){
        // TO print numbers
           for(int j=1;j<=i;j++){
            System.out.print(count+" ");
            count++;
           }
        
        System.out.println();
    }
}
public static void Triangle_01(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            if((i+j)%2==0){
                 System.out.print("1 ");
            }
            else 
            System.out.print("0 ");
        }
        System.out.println();
    }

}
public static void NumberPattern(int n){
      //01 st half
    for(int i=1;i<=n;i++){
        // no of left blank spaces
        for(int j=1;j<=(n+1-i)/2;j++){
            System.out.print(" ");
        }
        for(int j=0;j<2*i-1;j++){
            if(j%2==0){
                System.out.print(i);
            }
            else
            System.out.print(" ");

        }
        System.out.println();
    }
}
public static void ButterflyPattern(int n){
    for(int i=1;i<=n;i++){
        //For left stars
         for(int j=1;j<=i;j++){
            System.out.print("* ");
         }
        

        //For spaces
          for(int j=1;j<=2*(n- i);j++){
            System.out.print("  ");
          }



        //For Right Stars

          for(int j=1;j<=i;j++){
            System.out.print("* ");
         }

         //Next Line
         System.out.println();

    }
       //02nd half
    for(int i=n;i>=1;i--){
        //For left stars
         for(int j=1;j<=i;j++){
            System.out.print("* ");
         }
        

        //For spaces
          for(int j=1;j<=2*(n- i);j++){
            System.out.print("  ");
          }



        //For Right Stars

          for(int j=1;j<=i;j++){
            System.out.print("* ");
         }

         //Next Line
         System.out.println();

    }
}
public static void Solid_Rhombus(int n){
    for(int i=1;i<=n;i++){
        // spaces
        for(int j=1;j<=n-i;j++){
            System.out.print("  ");
        }
        // for Stars
        for(int j=1;j<=n;j++){
            System.out.print("* ");
        }
        //for next line
        System.out.println();
    }
}
public static void HollowRhombus(int n){
    //outer loop for no of lines
    for(int i=1;i<=n;i++){
        //No of spaces
       for(int j=1;j<=n-i;j++){
        System.out.print("  ");
       }
      
        //hollow Rectangle
        for(int j=1;j<=n;j++){
            if(i==1||i==n||j==1||j==n){
                System.out.print("* ");
            }
            else 
            System.out.print("  ");
        }

       //next line
       System.out.println();
    }
}
public static void DiamondPattern(int n){
    //1st half
    for(int i=1;i<=n;i++){
        // NO of spaces
        for(int j=1;j<=n-i;j++){
            System.out.print("  ");
        }


        //No of stars
         for(int j=1;j<=(2*i)-1;j++){
            System.out.print("* ");
         }

      //Next Line
      System.out.println();
      
    }
    //02 nd half
    for(int i=n;i>=1;i--){
        // NO of spaces
        for(int j=1;j<=n-i;j++){
            System.out.print("  ");
        }


        //No of stars
         for(int j=1;j<=(2*i)-1;j++){
            System.out.print("* ");
         }

      //Next Line
      System.out.println();
      
    }

    
}
  
    public static void main(String[] args) {
    DiamondPattern(8);
        
        
      
      
    }
}
      
     
       
    
