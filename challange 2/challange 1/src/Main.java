//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {

    FormeGeometriques[] formes = {
            new Cercle(3),
            new Rectangle(7, 5),
            new Triangle(8, 3)
    };

    for (FormeGeometriques f : formes) {
        System.out.println(f.toString()+"="+f.calculerAire());
    }





}
