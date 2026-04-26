package frecuencias;

import java.util.Scanner;

public class PruebaFrecuencias {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Año de nacimiento: ");
        int anio = sc.nextInt();

        FrecuenciasCardiacas f = new FrecuenciasCardiacas(nombre, anio);

        System.out.println("Edad: " + f.edad());
        System.out.println("Frecuencia máxima: " + f.frecuenciaMaxima());
        System.out.println("Rango: " + f.rangoFrecuencia());
    }
}