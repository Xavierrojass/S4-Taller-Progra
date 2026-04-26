package empleado;

import java.util.Scanner;

public class PruebaEmpleado {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Salario mensual: ");
        double salario = sc.nextDouble();

        Empleado e = new Empleado(nombre, apellido, salario);

        System.out.println("Salario anual: " + e.obtenerSalarioAnual());

        e.aumentarSalario();

        System.out.println("Salario anual con aumento: " + e.obtenerSalarioAnual());
    }
}