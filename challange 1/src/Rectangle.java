
public class Rectangle extends FormeGeometriques {
        private double hauteur;
        private double largeur;
        public Rectangle(double hauteur,double largeur) {
            this.hauteur = hauteur;
            this.largeur = largeur;
        }
    @Override
        public double calculerAire() {
            return hauteur * largeur;

    }
    @Override
    public String toString() {
        return "Rectangle{" +
                "hauteur=" + hauteur +
                ", largeur=" + largeur +
                '}';
    }

}
