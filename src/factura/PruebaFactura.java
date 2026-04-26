package factura;

import java.util.Scanner;

public class PruebaFactura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Numero pieza: ");
        String num = sc.nextLine();

        System.out.print("Descripcion: ");
        String desc = sc.nextLine();

        System.out.print("Cantidad: ");
        int cant = sc.nextInt();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        Factura f = new Factura(num, desc, cant, precio);

        System.out.println("Monto total: " + f.obtenerMontoFactura());
    }
}