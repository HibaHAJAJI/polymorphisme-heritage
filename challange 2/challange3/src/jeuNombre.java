import java.util.Random;
import java.util.Scanner;

public class jeuNombre {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        Random ran = new Random();
        int rand=ran.nextInt(10);
        int nombre = 0;
        System.out.println("---jeu--- :");
        while(nombre!=rand) {
            System.out.println("entrer un numbre: ");
            nombre = num.nextInt();
            if(nombre<rand) {
                System.out.println("Trop petit ! Essayez encore. ");
            }else if(nombre>rand) {
                System.out.println("Trop grand ! Essayez encore. ");
            }
        }

System.out.println("bravo !");
    }
}
