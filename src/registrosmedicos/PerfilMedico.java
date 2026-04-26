package registrosmedicos;

public class PerfilMedico {
    private String nombre;
    private int anioNacimiento;
    private double altura; // cm
    private double peso;   // kg

    public PerfilMedico(String nombre, int anioNacimiento, double altura, double peso) {
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
        this.altura = altura;
        this.peso = peso;
    }

    public int edad() {
        return 2026 - anioNacimiento;
    }

    public double bmi() {
        double alturaM = altura / 100;
        return peso / (alturaM * alturaM);
    }

    public int frecuenciaMaxima() {
        return 220 - edad();
    }
}