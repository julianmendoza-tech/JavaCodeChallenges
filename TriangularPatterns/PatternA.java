package TriangularPatterns;
import java.util.Scanner;

public class PatternA{
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        draw(size);
        sc.close();
    }

    private static void draw(int size){
        for(int row=0;row<size;row++){
            for(int col=0;col<size;col++){
                if(row>=col)
                    System.out.print("# ");
            }
            System.out.println();
        }
    }
}