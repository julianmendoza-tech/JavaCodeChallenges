package TriangularPatterns;
import java.util.Scanner;

public class PatternB {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int size=sc.nextInt();
        draw(size);
        sc.close();
    }

    private static void draw(int siz){
        for(int row=siz;row>=1;row--){
            for(int col=0;col<row;col++){
                System.out.print("# ");
            }
            System.out.println();
        }
    }
}
