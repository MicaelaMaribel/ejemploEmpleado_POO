public class Diseñador extends Empleado {

    private double bonusCreativo;

    public Diseñador(String nombre, double salarioBase,  double bonusCreativo) {
        super(nombre, salarioBase);
        this.bonusCreativo = bonusCreativo;
    }

    // Getters y Setters
    public double getBonusCreativo() {
        return bonusCreativo;
    }

    public void setBonusCreativo(double bonusCreativo) {
        this.bonusCreativo = bonusCreativo;
    }

    @Override
    public double calcularSueldo() {
        return getSalarioBase() + bonusCreativo;
    }
}