public class Triangle extends FormeGeometriques{
   private double base;
    private double hauteur;
    public Triangle(double base,double hauteur){
        this.base=base;
        this.hauteur=hauteur;
    }
@Override
    public double calculerAire(){
        return (base*hauteur)/2;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "base=" + base +
                ", hauteur=" + hauteur +
                '}';
    }
}
