import java.util.Scanner;

public class Rotation {
    public static void main(String[] args) {
        int [] tableau={1,2,3,4,5};
        int invers=tableau[tableau.length-1];
        for(int i=invers;i>0;i--){
            tableau[i]=tableau[i-1];
            System.out.print(tableau[i]+" ");
        }
    }
}

