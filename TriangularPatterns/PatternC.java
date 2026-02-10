package TriangularPatterns;
import java.util.Scanner;

public class PatternC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        drawPatternC(size);
        sc.close();

    }

    private static void drawPatternC(int tam){
        for(int row=0;row<tam;row++){
            for(int col=0;col<tam;col++){
                if(col>=row){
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
