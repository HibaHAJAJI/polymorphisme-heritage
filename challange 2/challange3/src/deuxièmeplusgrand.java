import java.util.Arrays;

public class deuxièmeplusgrand {
    public static void main(String[] args) {
        int [] num={4,2,9,1,6};
        Arrays.sort(num);
        int tab=num[num.length-2];
        System.out.println("la deuxiem plus grand est :"+tab);
    }
}
