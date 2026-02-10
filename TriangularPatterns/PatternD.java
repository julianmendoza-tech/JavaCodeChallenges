package TriangularPatterns;

import java.util.Scanner;

public class PatternD {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        drawPatD(size);
    }

    private static void drawPatD(int siz){
        for(int row=0;row<siz;row++){
            for(int col=0;col<siz;col++){
                if(col+row>=siz-1){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    
}
