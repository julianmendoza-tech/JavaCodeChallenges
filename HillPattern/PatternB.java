package HillPattern;

import java.util.Scanner;

public class PatternB {

    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        drawPatB(size);
        sc.close();
    }

    private static void drawPatB(int size){
        int min=0;
        int max=size*2-2;
        for(int row=0;row<size;row++){
            for(int col=0;col<size*2-1;col++){
                if(col>=min && col<=max){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
            min+=1;
            max-=1;
        }
    }

    
    
}
