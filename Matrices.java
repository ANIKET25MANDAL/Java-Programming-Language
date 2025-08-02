import java.util.*;
public class Matrices {
    public static boolean Search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==key){
                System.out.print("Key is found at index number"+"("+i+","+j+")");
                return true;
                }
            }
        }
        System.out.print("Key doesn't found");
        return false;
    }
    public static void printSpiral(int matrix[][]){
        int StartRow=0;
        int StartColumn=0;
        int endRow=matrix.length-1;
        int endColumn=matrix[0].length-1;
        while (StartRow<=endRow &&StartColumn<=endColumn) {
            //top
            for(int j=StartColumn;j<=endColumn;j++){
                System.out.print(matrix[StartRow][j]+" ");
            }
             
            //right
            for(int i=StartRow+1;i<=endRow;i++){
                System.out.print(matrix[i][endColumn]+" ");
            }

            //bottom
            for(int j=endColumn-1;j>=StartColumn;j--){
                if(StartRow==endRow){
                    break;
                }
                System.out.print(matrix[endRow][j]+" ");

            }
            //left
            for(int i=endRow-1;i>=StartRow+1;i--){
                if(StartColumn==endColumn){
                    break;
                }
                System.out.print(matrix[i][StartColumn]+" ");
            }
            StartColumn++;
            StartRow++;
            endColumn--;
            endRow--;
            
        }System.out.println();

    }
    public static int DiagonalSum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
              if(i==j){
                sum+=matrix[i][j];
              }
              else if(i+j==matrix.length-1){
                sum+=matrix[i][j];
              }
            }
        }
        return sum;
    }
    public static boolean staircaseSearch(int matrix[][],int key){
        int row=0;
        int column=matrix[0].length-1;
        while (row<matrix.length&&column>=0) {
            if(matrix[row][column]==key){
                System.out.print("found at index no"+"("+row+","+column+")");
                return true;
            }
            else if(key<matrix[row][column]){
                column--;
            }
            else{
                row++;
            }

            
        }
        System.out.println("Key not found");
        return false;

    }
    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40},
                          {15,25,35,45},
                          {27,29,37,48},
                          {32,33,39,50}};
        int key=33;
        staircaseSearch(matrix, key);
    }
    
}
