package empleado;

public class Empleado {
    private String nombre;
    private String apellido;
    private double salario;

    public Empleado(String nombre, String apellido, double salario) {
        this.nombre = nombre;
        this.apellido = apellido;

        if (salario > 0) {
            this.salario = salario;
        } else {
            this.salario = 0;
        }
    }

    public double obtenerSalarioAnual() {
        return salario * 12;
    }

    public void aumentarSalario() {
        salario = salario * 1.10;
    }
}