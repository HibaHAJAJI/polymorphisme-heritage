public class EmployeCommission extends  Employe{
    private double ventes;
    private double commission;
    public EmployeCommission(String nom,double salaireBase, double ventes,double commission){
        super(nom,salaireBase);
        this.commission=commission;
        this.ventes=ventes;
    }
    @Override
    public double calculerSalaire(){
        return getSalaireBase() + (ventes*commission);
    }

    @Override
    public String toString() {
        return "EmployeCommission{" +
                "ventes=" + ventes +
                ", commission=" + commission +
                '}';
    }
}
