package BoxPattern;

import java.util.Scanner;

public class PatternB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size= sc.nextInt();
        drawPatB(size);
        sc.close();
        
    }

    private static void drawPatB(int siz){
        for (int row=0;row<siz;row++){
            for(int col=0;col<siz;col++){
                if(row==0 || row==siz-1 || row==col){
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
