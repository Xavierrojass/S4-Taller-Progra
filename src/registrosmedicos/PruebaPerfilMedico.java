package registrosmedicos;

import java.util.Scanner;

public class PruebaPerfilMedico {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Año de nacimiento: ");
        int anio = sc.nextInt();

        System.out.print("Altura (cm): ");
        double altura = sc.nextDouble();

        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();

        PerfilMedico p = new PerfilMedico(nombre, anio, altura, peso);

        System.out.println("Edad: " + p.edad());
        System.out.println("BMI: " + p.bmi());
        System.out.println("Frecuencia máxima: " + p.frecuenciaMaxima());
    }
}