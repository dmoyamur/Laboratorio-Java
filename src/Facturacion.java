import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args){
        String nombreProd = "Zapatos";
        int precioProd = 120000;
        int cantProd = 0;
        double impuesto = 0.21;
        int dineroCliente = 200000;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el nombre del producto: ");
        String nombreProdComp = scanner.nextLine();
        scanner.nextLine();

        System.out.println("Ingresa el precio: ");
        int precioProdComp = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingresa la cantidad: ");
        int cantProdComp = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingresa el dinero que traes: ");
        int cantVrPagoComp = scanner.nextInt();
        scanner.nextLine();

        scanner.close();

        int subtotal = precioProdComp*cantProdComp;
        double totalPagar = subtotal+(subtotal*impuesto);
        int totalPagarCasExp = (int) totalPagar;

        boolean puedeComprar = cantVrPagoComp >= totalPagarCasExp;

        System.out.println("--- VALIDACION DE COMPRA --- ");
        System.out.println("\n Producto: "+nombreProdComp);
        System.out.println("Cantidad: "+cantProdComp);
        System.out.println("Valor Unitario: $"+precioProdComp);
        System.out.println("Sub-Total = $"+subtotal);
        System.out.println("Impuesto = $"+subtotal*impuesto);
        System.out.println("Total a Pagar: $"+totalPagar);
        System.out.println("Valor Ingresado para Pago: $"+cantVrPagoComp);
        System.out.println("Compra Aprobada?"+puedeComprar);
    }
}