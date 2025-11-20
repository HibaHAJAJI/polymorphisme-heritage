public class Employe {
    private String nom;
     private double salaireBase;

    public Employe(String nom,double salaireBase){
        this.nom=nom;
        this.salaireBase=salaireBase;
    }
    public Employe(String nom){
        this.nom=nom;
    }

    public double getSalaireBase() {
        return salaireBase;

    }
    public double calculerSalaire(){
        return 0;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "nom='" + nom + '\'' +
                ", salaireBase=" + salaireBase +
                '}';
    }
}
