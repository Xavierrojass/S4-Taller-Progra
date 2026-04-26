package fecha;

public class Fecha {
    private int mes;
    private int dia;
    private int anio;

    public Fecha(int mes, int dia, int anio) {
        this.mes = mes;
        this.dia = dia;
        this.anio = anio;
    }

    public String mostrarFecha() {
        return mes + "/" + dia + "/" + anio;
    }
}