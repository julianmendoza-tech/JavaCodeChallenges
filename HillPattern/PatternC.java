package HillPattern;

import java.util.Scanner;

public class PatternC {

    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        increase(size);
        decrease(size);
        sc.close();
    }

        private static void increase(int siz){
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

    private static void decrease(int size){
        int min=1;
        int max=size*2-3;
        for(int row=1;row<size;row++){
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

