import java.util.Scanner;

public class Distributeur {
    public static void main(String[] args) {
        System.out.println("=====menu===== ");
        System.out.println("1. Consulter le solde");
        System.out.println("2.  Dépôt");
        System.out.println("3. Retrait");
        System.out.println("4. Quitter");
        Scanner menu = new Scanner(System.in);
        int solde =400;
        int choix =0;
        System.out.println("Veuillez choisir le nombre: ");
        choix = menu.nextInt();
switch (choix){
    case 1:
        System.out.println("votre solde est : "+solde+"dh");
        break;
    case 2:
        System.out.println("entrer le nombre recharge :");
        int recharge = menu.nextInt();
        int somme =solde+recharge;
        System.out.println("votre solde est : "+somme+"dh");
     break;
     case 3:
         System.out.println("Entrer le nombre Retrait :");
         int retrait = menu.nextInt();
         int sous =solde-retrait;
         System.out.println("votre solde est : "+sous);
         break;
         case 4:
             System.out.println("quittez");
             break;
}
    }
}
