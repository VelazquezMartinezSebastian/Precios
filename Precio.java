import java.util.Scanner;

public class Precio{


    public static void main(String[] args){
        Scanner ingresar = new Scanner(System.in);


        double porcentajedescuento = 0.10;
        double total , descuento , totaldescuento;

        System.out.print("Ingresa el precio del Producto 1:");
        double precio1 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 2:");
        double precio2 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 3:");
        double precio3 = ingresar.nextDouble();

         System.out.print("Ingresa el precio del Producto 4:");
        double precio4 = ingresar.nextDouble();

        System.out.print("Ingresa el precio del Producto 5:");
        double precio5 = ingresar.nextDouble();


        total = precio1 + precio2 + precio3 + precio4 + precio5;

        descuento = total * porcentajedescuento;

        totaldescuento = total - descuento;

        System.out.println("Total $ :" +total);
        System.out.println("Descuento (10%)" +descuento);
        System.out.println("Total con Descuento $:" +totaldescuento);
        

        
    

    }
} 