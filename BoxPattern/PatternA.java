package BoxPattern;

import java.util.Scanner;

public class PatternA {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        drawPatA(size);

    }

    private static void drawPatA(int siz){
        for (int row=0;row<siz;row++){
            for(int col=0;col<siz;col++){
                if(row==0 || row==siz-1 || col==0 || col==siz-1){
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
