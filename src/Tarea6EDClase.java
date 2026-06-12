/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 34658
 */
public class Tarea6EDClase {
    private static final int MINIMO_PRODUCTOS_DESCUENTO = 3;
private static final double DESCUENTO_CANTIDAD = 5;
private static final double DESCUENTO_NORMAL = 0.8;
private static final double DESCUENTO_SIN_PRODUCTOS = 0.95;

    public void aplicarDescuento(double precioProducto, int numProductos)
    {
        double total;

       if(numProductos > MINIMO_PRODUCTOS_DESCUENTO)
    precioProducto -= DESCUENTO_CANTIDAD;

if (numProductos != 0){
    total = precioProducto * DESCUENTO_NORMAL;
    mostrarResultado(total);
}else {
    total = precioProducto * DESCUENTO_SIN_PRODUCTOS;
    mostrarResultado(total);
}

    } 

    private void mostrarResultado(double total){
        System.out.println("El total a pagar es:" + total);
        System.out.println("Enviado");
    }

} 