import com.sun.management.UnixOperatingSystemMXBean;

public class Compte {
    int numbre;
    double solde;
    public Compte(int numbre,double solde){
        this.numbre=numbre;
        this.solde=solde;
    }
    public void  verser(double mantant){
        solde += mantant;
    }
    public void retirer(double mantant){
        solde -=mantant;
    }
}
