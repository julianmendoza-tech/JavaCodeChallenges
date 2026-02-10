package HillPattern;

import java.util.Scanner;

public class PatternA {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        drawPatA(size);
        sc.close();

    }

    private static void drawPatA(int siz){
        int min=siz-1;
        int max=min;
        for (int row=0;row<siz;row++){
            for(int col=0;col<(siz*2-1);col++){
                if(col>= min && col<=max){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
            }
            min-=1;
            max+=1;
            System.out.println();
        }
    }
    
}

