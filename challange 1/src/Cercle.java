
public class Cercle extends FormeGeometriques{
    private double rayon;
    public Cercle(double rayon){
        this.rayon=rayon;
    }
@Override
    public double calculerAire(){
        return Math.PI*rayon*rayon;
    }
    @Override
    public String toString() {
        return "Cercle{" +
                "rayon=" + rayon +
                '}';
    }
}
