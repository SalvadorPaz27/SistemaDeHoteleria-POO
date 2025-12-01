/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Factura extends ComprobantePago {
    
    private String ruc;
    private String razonSocial;

    // Constructor que incluye los datos fiscales
    public Factura(String idComprobante, Estadia estadia, MetodoPago metodoPago, String ruc, String razonSocial) {
        super(idComprobante, estadia, metodoPago);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    @Override
    public double calcularImpuestos() {
        // El IGV para facturas es del 18% sobre la base imponible
        return this.montoBase * 0.18;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=== FACTURA ELECTRÓNICA ===");
        System.out.println("RUC: " + ruc);
        System.out.println("Razón Social: " + razonSocial);
        // Llamamos al método padre para mostrar los montos y detalles comunes
        super.mostrarDatos();
    }
    
    // Getters
    public String getRuc() { return ruc; }
    public String getRazonSocial() { return razonSocial; }
}