/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uea_semana13_método;

/**
 *
 * @author Angel
 */
public class UEA_SEMANA13_MÉTODO {

    /**
,
     * @param args */
   
    public static void main(String[] args) {
        
        double precio = 2.75;
        int cantidad = 3;
        
        double resultado = calcularTotalCompra (precio, cantidad);
        
        System.out.println("--- Recibo de Compra de Encebollados ---");
        System.out.println();
        System.out.println("Precio por unidad: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total a pagar: $" + resultado);
        System.out.println();
        
    }
    public static double calcularTotalCompra (double precio, int cantidad){
     
        double total = precio * cantidad;
        return total;
        
    }
  
}
