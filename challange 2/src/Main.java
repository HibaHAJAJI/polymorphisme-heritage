//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

Employe ec =new EmployeCommission("sara",2300,23,24);
Employe eh = new EmployeHoraire("zin",240,23);

ec.calculerSalaire();
eh.calculerSalaire();
    System.out.println(eh.calculerSalaire());
    System.out.println(ec.calculerSalaire());

    }

