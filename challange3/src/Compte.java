import java.util.Scanner;

public class Compte {
        public static void main(String[] args) {
            Scanner var = new Scanner(System.in);
            System.out.println("entrer un nombre: ");
            int num = var.nextInt();

            for(int i = num; i >= 0; --i) {
                System.out.println(i + " ");
            }

        }
    }

