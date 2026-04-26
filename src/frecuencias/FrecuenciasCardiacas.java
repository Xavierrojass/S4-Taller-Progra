package frecuencias;

public class FrecuenciasCardiacas {
    private String nombre;
    private int anioNacimiento;

    public FrecuenciasCardiacas(String nombre, int anioNacimiento) {
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
    }

    public int edad() {
        return 2026 - anioNacimiento;
    }

    public int frecuenciaMaxima() {
        return 220 - edad();
    }

    public String rangoFrecuencia() {
        int max = frecuenciaMaxima();
        return (max * 50 / 100) + " - " + (max * 85 / 100);
    }
}