/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Boleta extends ComprobantePago {

    public Boleta(String idComprobante, Estadia estadia, MetodoPago metodoPago) {
        super(idComprobante, estadia, metodoPago);
    }

    @Override
    public double calcularImpuestos() {
        // En el caso de Boleta (Consumidor Final), el cálculo base del IGV es el mismo (18%),
        // pero se separa en este método por si la regla de negocio cambia 
        // (ej. RUS sin impuestos, o redondeos específicos).
        return this.montoBase * 0.18;
    }
    
    // Al mostrar datos, indicamos que es una BOLETA DE VENTA
    @Override
    public void mostrarDatos() {
        System.out.println("=== BOLETA DE VENTA ELECTRÓNICA ===");
        super.mostrarDatos();
    }
}