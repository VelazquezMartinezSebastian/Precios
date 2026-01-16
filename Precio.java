import java.util.Scanner;

public class Precio{


    public static void main(String[] args){
        Scanner ingresar = new Scanner(System.in);


        double porcentajedescuento = 0.10;
        double total , descuento , totaldescuento;

        System.out.print("Ingresa el precio del Producto 1:");
        double precio1 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 1:");
        double precio2 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 1:");
        double precio3 = ingresar.nextDouble();

         System.out.print("Ingresa el precio del Producto 1:");
        double precio4 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 1:");
        double precio5 = ingresar.nextDouble();


        total = precio1 + precio2 + precio3 + precio4 + precio5;

        descuento = total * porcentajedescuento;

        totaldescuento = total - descuento;

        System.out.print("Total $ :" +total);
        System.out.print("Descuento (10%)" +descuento);
        System.out.print("Total con Descuento $:" +totaldescuento);
        

        
    

    }
} 