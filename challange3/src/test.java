import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

 public class test{
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            ArrayList<Integer> tab = new ArrayList<>();
            HashMap<Integer, Integer> compte = new HashMap<>();
            System.out.println("entre longeur de tab: ");
            int l = input.nextInt();
            int elmnt;
            int c;
            for(int i = 0; i < l; i++){
                System.out.println("entre la "+(i+1)+" valeur :");
                elmnt = input.nextInt();
                tab.add(elmnt);
            }
            for(int i = 0; i < l; i++){
                if(compte.get(tab.get(i)) == null) {
                    c=0;
                    for (int j = 0; j < l; j++) {
                        if(tab.get(i) == tab.get(j))
                            c++;
                    }
                    compte.put(tab.get(i),c);
                }
            }
            System.out.println(compte);
        }
    }

